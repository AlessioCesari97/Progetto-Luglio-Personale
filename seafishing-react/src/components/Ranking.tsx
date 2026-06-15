import {

    useEffect,
    useState

} from "react";


import type {

    RankingRow

} from "../types";


import {

    getRanking

} from "../services/rankingService";




interface Props{

    competitionId:number | null;

}




function Ranking({competitionId}:Props){



    const [ranking,setRanking] =
        useState<RankingRow[]>([]);





    useEffect(()=>{


        if(competitionId===null){

            return;

        }


        const id =
            competitionId;



        async function load(){


            try{


                const data =
                    await getRanking(id);


                setRanking(data);


            }

            catch(error){

                console.log(error);

            }


        }


        load();


    },[competitionId]);







    return(


        <div className="ranking-card">



            <h2>

                🎣 Classifica gara

            </h2>





            <table className="ranking-table">



                <thead>


                <tr>

                    <th>Posizione</th>

                    <th>Pescatore</th>

                    <th>Peso totale</th>

                    <th>Catture</th>

                </tr>


                </thead>






                <tbody>


                {

                    ranking.map(

                        (item,index)=>(


                            <tr key={index}>


                                <td>

                                    🏅 {index+1}

                                </td>



                                <td>

                                    {item.fisherman}

                                </td>




                                <td>

                                    {item.totalWeight} kg

                                </td>



                                <td>

                                    {item.totalCatches}

                                </td>



                            </tr>


                        )

                    )

                }


                </tbody>


            </table>






            {

                ranking.length===0 &&


                <p className="empty">

                    Nessuna cattura registrata

                </p>

            }




        </div>


    );


}



export default Ranking;