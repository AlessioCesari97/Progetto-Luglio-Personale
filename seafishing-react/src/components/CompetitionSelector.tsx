import {

    useEffect,
    useState

} from "react";



import type {

    Competition

} from "../types";



import {

    getCompetitions

} from "../services/competitionService";






interface Props{

    onSelect:(id:number)=>void;

}







function CompetitionSelector(
    {onSelect}:Props
){



    const [competitions,setCompetitions] =
        useState<Competition[]>([]);





    useEffect(()=>{


        async function load(){


            try{


                const data =
                    await getCompetitions();



                setCompetitions(data);



                if(data.length>0){

                    onSelect(data[0].id);

                }



            }
            catch(error){

                console.log(error);

            }


        }



        load();



    },[]);







    return(

        <div className="card shadow mb-4">

            <div className="card-body">


                <h3>

                    🏆 Seleziona competizione

                </h3>



                <select

                    className="form-select mt-3"

                    onChange={
                        e =>
                            onSelect(
                                Number(e.target.value)
                            )
                    }>


                    {
                        competitions.map(

                            competition=>(


                                <option

                                    key={competition.id}

                                    value={competition.id}>


                                    {competition.name}


                                </option>


                            )

                        )
                    }


                </select>



            </div>

        </div>

    );


}



export default CompetitionSelector;