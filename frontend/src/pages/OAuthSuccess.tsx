import  {useEffect, useState} from 'react';
import useAuth from "@/auth/store.ts";
import {refreshToken} from "@/services/AuthService";
import toast from "react-hot-toast";
import {Spinner} from "@/components/ui/spinner.tsx";
import {useNavigate} from "react-router";

function OAuthSuccess() {

    const [isRefreshing, setIsRefreshing] = useState<boolean>(false);
    const changeLocalLoginData = useAuth((state) =>  state.changeLocalLoginData);
    const navigate = useNavigate()

    useEffect(() => {
        async function getAccessToken(){

            if(!isRefreshing) {
                setIsRefreshing(true);

                try {
                    const responseLoginData = await refreshToken()
                    // login:
                    changeLocalLoginData(
                        responseLoginData.accessToken,
                        responseLoginData.user,
                        true
                    );

                    toast.success("Login success!!!");
                    navigate("/dashboard");
                } catch (error){
                    toast.error("Error while logging in!");
                    navigate("/login");
                } finally {
                    setIsRefreshing(false);
                }
            }
        }
        void getAccessToken();
    }, [changeLocalLoginData, isRefreshing, navigate]);
    return (
        <div className="p-10 flex flex-col gap-3 justify-center items-center ">
            <Spinner />
            <h1 className="text-2xl font-semibold">Please wait...</h1>
        </div>
    );
}

export default OAuthSuccess;