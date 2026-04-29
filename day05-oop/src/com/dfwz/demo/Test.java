package com.dfwz.demo;

public class Test {
    public static void main(String[] args) {
        Movie[] movies=new Movie[6];
        movies[0]=new Movie(1,"战狼2",10.0,"吴京");
        movies[1]=new Movie(2,"夏洛特烦恼",9.7,"沈腾");
        movies[2]=new Movie(3,"让子弹飞",9.2,"姜文");
        movies[3]=new Movie(4,"红海行动",10.8,"张译");
        movies[4]=new Movie(5,"流浪地球",11.4,"吴京");
        movies[5]=new Movie(6,"唐人街探案2",12.0,"王宝强");

        MovieOperator operator=new MovieOperator(movies);
        operator.printAllMovies();
        operator.searchMovieById();
    }
}
