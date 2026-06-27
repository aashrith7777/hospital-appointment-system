import { Outlet } from "react-router-dom";
import Navbar from "./Navbar";
import Footer from "./Footer";
import "./MainLayout.css";

const MainLayout = () => {
    return (
        <div className="main-layout">

            <Navbar />

            <main
                className="main-content"
                style={{
                    minHeight: "calc(100vh - 180px)",
                    backgroundColor: "#F5F8FC"
                }}
            >
                <Outlet />
            </main>

            <Footer />

        </div>
    );
};

export default MainLayout;