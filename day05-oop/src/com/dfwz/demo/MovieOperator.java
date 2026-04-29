package com.dfwz.demo;

import java.util.Scanner;

public class MovieOperator {
    private Movie[] movies;
    public MovieOperator(){}
    public MovieOperator(Movie[] movies){
        this.movies=movies;
    }

    public void printAllMovies(){
        System.out.println("-----------------------以下为电影信息---------------------------");
        for(int i=0;i<movies.length;i++){
            System.out.println(movies[i].getId()+"\t"+movies[i].getName()+"\t"+movies[i].getPrice()+"\t"+movies[i].getActor());
        }
    }

    public void searchMovieById(){
        System.out.println("请输入id：");
        Scanner sc=new Scanner(System.in);
        int id=sc.nextInt();
        for(int i=0;i<movies.length;i++){
            if(movies[i].getId()==id){
                System.out.println(movies[i].getId()+"\t"+movies[i].getName()+"\t"+movies[i].getPrice()+"\t"+movies[i].getActor());
                return;
            }
        }
        System.out.println("未找到");
    }
}
