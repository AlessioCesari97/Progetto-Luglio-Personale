package it.uniroma3.seafishinghub.dto;



public class RankingDTO {



    private String fisherman;


    private Double totalWeight;


    private Long totalCatches;






    public RankingDTO(

            String fisherman,

            Double totalWeight,

            Long totalCatches){



        this.fisherman =
                fisherman;


        this.totalWeight =
                totalWeight;


        this.totalCatches =
                totalCatches;

    }







    public String getFisherman(){

        return fisherman;

    }



    public void setFisherman(String fisherman){

        this.fisherman = fisherman;

    }







    public Double getTotalWeight(){

        return totalWeight;

    }



    public void setTotalWeight(Double totalWeight){

        this.totalWeight = totalWeight;

    }







    public Long getTotalCatches(){

        return totalCatches;

    }



    public void setTotalCatches(Long totalCatches){

        this.totalCatches = totalCatches;

    }


}