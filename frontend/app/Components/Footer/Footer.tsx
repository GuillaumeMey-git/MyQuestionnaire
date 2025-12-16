"use client";

import styles from "./footer.module.css";
import { useAppDispatch, useAppSelector } from "../../redux/hook";
import { logout } from "../../redux/slices/userSlice";

export default function Footer() {
    const dispatch = useAppDispatch();
    const user = useAppSelector((state) => state.user);

    const handleLogout = () => {
        dispatch(logout());
    };

    return (
        <footer className={styles.footer}>
            {user?.token && (
                <button onClick={handleLogout}>Logout</button>
            )}
        </footer>
    );
}
