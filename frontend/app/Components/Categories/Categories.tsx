"use client"

import Link from "next/link";
import styles from "./categories.module.css";
import { useEffect, useState } from "react";


export default function Categories() {
    const API_URL = process.env.NEXT_PUBLIC_API_URL;
    const [list, setList] = useState<Array<{ id: number; categoryName: string }>>([]);

    useEffect(() => {
        fetch(`${API_URL}/categories`)
            .then(res => res.json())
            .then(data => {
                setList(data);
            });
    },[]);

    const display = list.map((item) =>
    <li key={item.id}>
        <Link href={`/categorie/?id=${item.id}`}>{item.categoryName}</Link>
    </li>
    );
    
    return (
        <nav>
            <ul className={styles.container}>
                {display}
            </ul>
        </nav>
    );
}
