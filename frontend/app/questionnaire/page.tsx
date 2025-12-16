"use client";

import { useSearchParams } from "next/navigation";
import { useState, useEffect } from "react";
import Styles from "./page.module.css";
import Header from "../Components/Header/Header";
import Footer from "../Components/Footer/Footer";

export default function QuestionnairePage() {
    const API_URL = process.env.NEXT_PUBLIC_API_URL;
    const searchParams = useSearchParams();
    const id = searchParams.get("id");

    const [questionnaire, setQuestionnaire] = useState<any>(null);
    const [obj, setObj] = useState<any[]>([]);
    const [selected, setSelected] = useState<Record<number, number>>({});
    const [score, setScore] = useState(0);

    const handleClick = (questionId: number, response: any) => {
        if (selected[questionId] !== undefined) return;

        setSelected(prev => ({
            ...prev,
            [questionId]: response.id
        }));

        if (response.isRight) setScore(prev => prev + 1);
    };

    useEffect(() => {
        fetch(`${API_URL}/questionnaires/${id}/complete`)
            .then(res => res.json())
            .then(data => {
                setQuestionnaire(data.questionnaire);
                setObj(data.questions);
            });
    }, [id]);

    return (
        <main>
            <Header/>
            {questionnaire && (
                <p className={Styles.titre}>
                    Quizz {questionnaire.title} [{questionnaire.categoryName}]
                </p>
            )}

            {obj.map((entry) => {
                const q = entry.question;
                const userChoice = selected[q.id];

                return (
                    <div key={q.id}>
                        <h2 className={Styles.question}>{q.text}</h2>

                        <div className={Styles.repContainer}>
                            {entry.responses.map(response => {

                                let className = "";

                                if (userChoice !== undefined) {
                                    if (response.isRight) className = Styles.correct;
                                    else if (response.id === userChoice) className = Styles.wrong;
                                }

                                return (
                                    <button
                                        key={response.id}
                                        className={className}
                                        onClick={() => handleClick(q.id, response)}
                                        disabled={userChoice !== undefined}
                                    >
                                        {response.text}
                                    </button>
                                );
                            })}
                        </div>
                    </div>
                );
            })}

            <p className={Styles.score}>Vous avez {score} pts</p>
            <Footer />
        </main>
    );
}
