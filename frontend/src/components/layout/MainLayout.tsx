import { Outlet } from "react-router-dom";
import "./MainLayout.css";
import Navbar from "./Navbar";
import Footer from "./Footer";

const MainLayout = () => {

    return (

        <>

            <Navbar />

            <main
                style={{
                    minHeight: "80vh",
                    background: "#F5F8FC"
                }}
            >

                <Outlet />

            </main>

            <Footer />

        </>

    );

};

export default MainLayout;