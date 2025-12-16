"use client";

import styles from "./page.module.css";
import { useAppDispatch } from "../redux/hook";
import { loginSuccess } from "../redux/slices/userSlice";
import { useState } from "react";
import { useRouter } from "next/navigation";
import Link from "next/link";

export default function SignupPage() {
    const API_URL = process.env.NEXT_PUBLIC_API_URL;
    const dispatch = useAppDispatch();
    const router = useRouter();

    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [passwordVerif, setPasswordVerif] = useState("");
    const [username, setUsername] = useState("");

    const [msgEmail, setMsgEmail] = useState("");
    const [msgPassword, setMsgPassword] = useState("");
    const [msgError, setMsgError] = useState("");

    function validateEmail(email: string) {
        const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        return emailRegex.test(email);
    }

    function validatePassword(password: string, confirmPassword: string) {
        return password === confirmPassword;
    }

    function signup() {
        if (!validateEmail(email)) {
            setMsgEmail("Email invalide");
            return;
        } else {
            setMsgEmail("");
        }

        if (!validatePassword(password, passwordVerif)) {
            setMsgPassword("Les mots de passe ne correspondent pas");
            return;
        } else {
            setMsgPassword("");
        }

        fetch(`${API_URL}/users/create`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ email, username, password }),
        })
            .then(async (response) => {
                const data = await response.json();

                if (!response.ok) {
                    setMsgError(data.error || "Une erreur est survenue");
                    return;
                }

                dispatch(
                    loginSuccess({
                        token: data.token,
                        id: data.id,
                        email: data.email,
                        username: data.username,
                    })
                );

                router.push("/");
            })
            .catch(() => {
                setMsgError("Erreur réseau, veuillez réessayer.");
            });
    }

    return (
        <main className={styles.main}>
            <div className={styles.card}>
                <h2 className={styles.title}>Inscription</h2>

                {msgError && <div className={styles.error}>{msgError}</div>}

                <div className={styles.form}>
                    <label className={styles.label}>Adresse e-mail</label>
                    <input
                        className={styles.input}
                        type="email"
                        value={email}
                        onChange={(e) => setEmail(e.target.value)}
                    />
                    {msgEmail && <span className={styles.validation}>{msgEmail}</span>}

                    <label className={styles.label}>Username</label>
                    <input
                        className={styles.input}
                        type="text"
                        value={username}
                        onChange={(e) => setUsername(e.target.value)}
                    />

                    <label className={styles.label}>Mot de passe</label>
                    <input
                        className={styles.input}
                        type="password"
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                    />

                    <label className={styles.label}>Confirmation mot de passe</label>
                    <input
                        className={styles.input}
                        type="password"
                        value={passwordVerif}
                        onChange={(e) => setPasswordVerif(e.target.value)}
                    />
                    {msgPassword && (
                        <span className={styles.validation}>{msgPassword}</span>
                    )}

                    <button className={styles.button} onClick={signup}>
                        S'inscrire
                    </button>

                    <Link className={styles.link} href="/login">
                        Déjà inscrit ?
                    </Link>
                </div>
            </div>
        </main>
    );
}
