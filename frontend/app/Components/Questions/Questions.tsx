"use client"

import Link from "next/link";
import styles from "./questions.module.css";
import { useEffect, useState } from "react";


export default function Questions() {
    const API_URL = process.env.NEXT_PUBLIC_API_URL;
    const [list, setList] = useState<Array<{ id: number; categoryName: string; title: string }>>([]);

    useEffect(() => {
    fetch(`${API_URL}/questionnaires`)
        .then(res => res.json())
        .then(data => {
            setList(data);
        });
    },[]);


    const display = list.map((item) =>
    <li key={item.id}>
        <Link href={`/questionnaire/?id=${item.id}`}>[{item.categoryName}] - {item.title}</Link>
    </li>
    );


    return (
        <main className={styles.container}>
            <h1>Questionnaires:</h1>
            <p className={styles.p}>Voici la liste des questionnaire, faites de votre mieux !</p>
            {display}
        </main>
    );
}
