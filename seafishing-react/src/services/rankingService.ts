import axios from "axios";


import type {
    RankingRow
} from "../types";




export async function getRanking(
    id:number
){


    const response =
        await axios.get<RankingRow[]>(

            `http://localhost:8082/api/ranking/${id}`

        );


    return response.data;


}