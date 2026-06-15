import axios from "axios";

import type {
    Competition
} from "../types";



const API =
    "http://localhost:8082/api/competitions";




export async function getCompetitions(){


    const response =
        await axios.get<Competition[]>(API);


    return response.data;


}