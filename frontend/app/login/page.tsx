"use client";

import styles from "./page.module.css";
import { useAppDispatch } from "../redux/hook";
import { loginSuccess } from "../redux/slices/userSlice";
import { useState } from "react";
import { useRouter } from "next/navigation";
import Link from "next/link";

export default function Home() {
    const API_URL = process.env.NEXT_PUBLIC_API_URL;
    const dispatch = useAppDispatch();
    const router = useRouter();

    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [msgError, setMsgError] = useState("");

    const signin = async () => {
        if (!email || !password) return;

        try {
            const response = await fetch(`${API_URL}/users/login`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({ email, password }),
            });

            if (!response.ok) {
                setMsgError("Identifiants incorrects");
                return;
            }

            const data = await response.json();

            dispatch(
                loginSuccess({
                    token: data.token,
                    id: data.id,
                    email: data.email,
                    username: data.username,
                })
            );

            router.push("/");
        } catch {
            setMsgError("Erreur réseau, veuillez réessayer.");
        }
    };

    return (
        <main className={styles.main}>
            <div className={styles.card}>
                <h2 className={styles.title}>Connexion</h2>

                {msgError && <div className={styles.error}>{msgError}</div>}

                <form
                    className={styles.form}
                    onSubmit={(e) => {
                        e.preventDefault();
                        signin();
                    }}
                >
                    <label className={styles.label}>Email</label>
                    <input
                        className={styles.input}
                        type="email"
                        value={email}
                        onChange={(e) => setEmail(e.target.value)}
                    />

                    <label className={styles.label}>Mot de passe</label>
                    <input
                        className={styles.input}
                        type="password"
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                    />

                    <button className={styles.button} type="submit">
                        Se connecter
                    </button>
                </form>

                <Link className={styles.link} href="/signup">
                    Pas encore inscrit ?
                </Link>
            </div>
        </main>
    );
}
