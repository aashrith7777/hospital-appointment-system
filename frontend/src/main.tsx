import React from "react";
import ReactDOM from "react-dom/client";

import App from "./App";

import "./styles/theme.css";
import "./styles/globals.css";
import "./styles/components.css";
import "./styles/animations.css";
import "./styles/responsive.css";

import "bootstrap/dist/css/bootstrap.min.css";
import "bootstrap/dist/js/bootstrap.bundle.min.js";

import "react-toastify/dist/ReactToastify.css";

import "./index.css";

ReactDOM.createRoot(

    document.getElementById("root")!

).render(

    <React.StrictMode>

        

            <App />

        

    </React.StrictMode>

);