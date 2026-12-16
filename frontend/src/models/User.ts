export  default interface User {
    id:string;
    email:string;
    name:string;
    enable:boolean;
    roles?:{ id:string; name:string }[];
    image?:string;
    createdAt?:string;
    updatedAt?:string;
    provider:string;
}