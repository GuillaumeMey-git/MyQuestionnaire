"use client";

import { useState, useEffect } from "react";
import { useRouter } from "next/navigation";
import Header from "../Components/Header/Header";
import Footer from "../Components/Footer/Footer";
import styles from "./page.module.css";

export default function CreerQuestionnairePage() {
    const router = useRouter();
    const [errorMessage, setErrorMessage] = useState<string | null>(null);
    const API_URL = process.env.NEXT_PUBLIC_API_URL;

    // Charges catégories

    const [catlist, setCatlist] = useState<Array<{ id: number; categoryName: string }>>([]);

    useEffect(() => {
        fetch(`${API_URL}/api/categories`)
            .then(res => res.json())
            .then(data => setCatlist(data));
    }, []);


    const [title, setTitle] = useState("");
    const [idCatSelected, setIdCatSelected] = useState<number | undefined>();



    // 5 questions → tableau dynamique
    const [questions, setQuestions] = useState(
        Array.from({ length: 5 }, () => ({
            text: "",
            responses: ["", "", "", ""],
            correct: null as number | null
        }))
    );


    //  Mise à jour d’une question

    const updateQuestionText = (index: number, text: string) => {
        const clone = [...questions];
        clone[index].text = text;
        setQuestions(clone);
    };

    const updateResponse = (qIndex: number, rIndex: number, text: string) => {
        const clone = [...questions];
        clone[qIndex].responses[rIndex] = text;
        setQuestions(clone);
    };

    const updateCorrect = (qIndex: number, val: number) => {
        const clone = [...questions];
        clone[qIndex].correct = val;
        setQuestions(clone);
    };


    //  Construction requette finale

    const body = {
        questionnaire: {
            title: title,
            iduser: 1,
            idcategorie: idCatSelected
        },

        questions: questions.map(q => ({
            question: { text: q.text },
            responses: q.responses.map((r, i) => ({
                text: r,
                isRight: q.correct === i + 1
            }))
        }))
    };


const handleSubmit = () => {
    setErrorMessage(null);
    fetch(`${API_URL}/questionnaires/complete`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
        },
        body: JSON.stringify(body),
    })
    .then(async (res) => {

        if (!res.ok) {
            const errorData = await res.json().catch(() => null);
            setErrorMessage(
                errorData?.message || "Erreur lors de la création du questionnaire"
            );
            return null;
        }

        return res.json();
    })
    .then((data) => {
        if (!data) return;

        const questionnaireId = data.id || data.questionnaire?.id;
        router.push(`/questionnaire/?id=${questionnaireId}`);
    })
    .catch(() => {
        setErrorMessage("Erreur réseau, veuillez réessayer.");
    });
};






    return (
        <main>
            <Header/>
            <h2 className={styles.titre}>Créer un questionnaire</h2>

                {errorMessage && (
                    <p className={styles.error}>{errorMessage}</p>
                )}

            <div className={styles.allQuestionnaire}>

                <div className={styles.categorieContainer}>
                    <p>Quelle est la catégorie du questionnaire ?</p>
                    <select
                        className={styles.select}
                        value={idCatSelected ?? ""}
                        onChange={(e) => setIdCatSelected(Number(e.target.value))}
                    >
                        <option value="">Sélectionner une catégorie</option>

                        {catlist.map(cat => (
                            <option key={cat.id} value={cat.id}>
                                {cat.categoryName}
                            </option>
                        ))}
                    </select>                    
                </div>

                <div  className={styles.nomQuestionnaire}>
                    <p>Quel est le nom du questionnaire ?</p>
                    <input
                        type="text"
                        placeholder="Mon questionnaire"
                        value={title}
                        onChange={(e) => setTitle(e.target.value)}
                    />                    
                </div>



                {questions.map((q, qi) => (
                    <div key={qi}>
                        <p  className={styles.question}>Question {qi + 1} :</p>

                        <input
                            className={styles.questionInput}
                            type="text"
                            placeholder="Intitulé"
                            value={q.text}
                            onChange={(e) => updateQuestionText(qi, e.target.value)}
                        />

                        <div className={styles.reponses}>
                            {q.responses.map((r, ri) => (
                                <label key={ri} style={{ display: "block", marginTop: "5px" }}>
                                    <input
                                        type="radio"
                                        name={`correct-${qi}`}
                                        checked={q.correct === ri + 1}
                                        onChange={() => updateCorrect(qi, ri + 1)}
                                    />
                                    <input
                                        type="text"
                                        placeholder={`Réponse ${ri + 1}`}
                                        value={r}
                                        onChange={(e) => updateResponse(qi, ri, e.target.value)}
                                    />
                                </label>
                            ))}
                        </div>
                    </div>
                ))}


            </div>
            <button className={styles.envoyer} onClick={() => handleSubmit()}>Envoyer</button>
            <Footer/>
        </main>
    );
}
