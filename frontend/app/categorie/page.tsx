"use client";

import { useSearchParams } from "next/navigation";
import { useState, useEffect } from "react";
import Link from "next/link";
import Header from "../Components/Header/Header";
import Footer from "../Components/Footer/Footer";
import styles from "./page.module.css";


export default function CategoriePage() {
    const API_URL = process.env.NEXT_PUBLIC_API_URL;

    const searchParams = useSearchParams();
    const id = searchParams.get("id");
    const [catName, setCatName]= useState();
    const [list, setList] = useState<Array<{ id: number; title: string }>>([]);

    useEffect(() => {
        if (!id) return;

        fetch(`${API_URL}/questionnaires/category/${id}`)
            .then(res => res.json())
            .then(data => {
                setList(data);
            });
        }, [id]);

        const display = list.map((item) =>
        <li key={item.id}>
            <Link href={`/questionnaire?id=${item.id}`}>{item.title}</Link>
        </li>
    );

    useEffect(() => {
        fetch(`http://localhost:8080/api/categories/${id}`)
            .then(response => response.json())
            .then(data=> 
                setCatName(data.categoryName));
    },[]);

    return (
        <main>
            <Header/>
            <p className={styles.titre}>Liste des questionnaires de la catégorie {catName} :</p>
            <ul className={styles.container}>
                {display}
            </ul>
            <Footer/>
        </main>
    );
}
