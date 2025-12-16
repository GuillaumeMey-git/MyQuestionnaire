"use client";

import styles from "./header.module.css";
import { useAppSelector } from "../../redux/hook";
import Link from "next/link";

export default function Header() {
    const user = useAppSelector((state) => state.user);

    return (
        <header className={styles.header}>
        <Link href="/">MyQuestionnaire</Link>

        <div className={styles.blocname}>
            {user && user.username ? (
                <div className={styles.blocname}>
                    <Link href="/creerquestionnaire">Creer questionnaire</Link>
                    <p>{user.username}</p>                    
                </div>


            ) : (
                <div>
                <Link href="/login">Login</Link>
                </div>
            )}
        </div>
    </header>       
    );
}
