import styles from "./page.module.css";
import Header from "./Components/Header/Header";
import Footer from "./Components/Footer/Footer";
import Categories from "./Components/Categories/Categories";
import Questions from "./Components/Questions/Questions"

export default function Home() {
  return (
    <div className={styles.page}>
      <Header/>
        <Categories />
      <main>
        <Questions/>        
      </main>
      <Footer/>
    </div>
  );
}
