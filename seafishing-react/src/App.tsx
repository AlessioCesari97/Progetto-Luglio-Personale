import {

  useState

} from "react";



import CompetitionSelector
  from "./components/CompetitionSelector";


import Ranking
  from "./components/Ranking";



import "./App.css";







function App(){



  const [competitionId,setCompetitionId] =
      useState<number|null>(null);







  return(


      <>


        <nav className="navbar navbar-dark bg-dark">

          <div className="container">

                    <span className="navbar-brand">

                        🎣 SeaFishingHub Ranking

                    </span>

          </div>

        </nav>






        <div className="container mt-5">


          <CompetitionSelector

              onSelect={setCompetitionId}

          />



          <Ranking

              competitionId={competitionId}

          />



        </div>



      </>


  );



}



export default App;
