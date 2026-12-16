import { GithubIcon } from "@/components/shared/GithubIcon.tsx";
import { GoogleIcon } from "@/components/shared/GoogleIconProps.tsx";
import { Button } from "@/components/ui/button.tsx";
import {NavLink} from "react-router";

function OAuth2Buttons() {
  return (
    <div className="space-y-3">
        <NavLink to={`${import.meta.env.VITE_BASE_URL || 'http://localhost:8083'}/oauth2/authorization/google`}
                 className={"block"}>
      <Button
        type="button"
        variant="outline"
        className="w-full rounded-2xl flex cursor-pointer items-center gap-2">
        <GoogleIcon /> Continue with Google
      </Button>
        </NavLink>
        <NavLink to={`${import.meta.env.VITE_BASE_URL || 'http://localhost:8083'}/oauth2/authorization/github`} className={"block"}>
      <Button
        type="button"
        variant="outline"
        className="w-full rounded-2xl flex cursor-pointer items-center gap-2"
        >
        <GithubIcon />
        Continue with GitHub
      </Button>
    </NavLink>
    </div>
  );
}

export default OAuth2Buttons;
