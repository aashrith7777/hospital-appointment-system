import AppRouter from "./router/AppRouter";
import { ToastContainer } from "react-toastify";
import { AuthProvider } from "./context/AuthContext";

function App() {

    return (

        <AuthProvider>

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

        </AuthProvider>

    );

}

export default App;