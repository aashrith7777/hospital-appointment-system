import AppRouter from "./router/AppRouter";

import { ToastContainer } from "react-toastify";

function App() {

    return (

        <>

            <AppRouter />

            <ToastContainer

                position="top-right"

                autoClose={2500}

                hideProgressBar={false}

                newestOnTop

                closeOnClick

                pauseOnHover

                draggable

                theme="colored"

            />

        </>

    );

}

export default App;