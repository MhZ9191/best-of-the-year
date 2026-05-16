package org.lessons.java.best_of_the_year.controllers;

import org.lessons.java.best_of_the_year.classes.*;
import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping("/")
public class HomeController {
    
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("name","Jasmin");
        return "index";
    }
    
    @GetMapping("/movies")
    public String movies(Model model) {
        model.addAttribute("name","Jasmin");
        model.addAttribute("movies",getBestMovies());
        return "movies";
    }
    
    @GetMapping("/songs")
    public String songs(Model model){
        model.addAttribute("name","Jasmin");
        model.addAttribute("songs",getBestSongs());
        return "songs";
    }

    @GetMapping("/movies/{id}")
    public String movieId(Model model,@PathVariable String id) {
        model.addAttribute("name","Jasmin");
        ArrayList<Movie> tmp = getBestMovies();
        model.addAttribute("movie",tmp.get(Integer.parseInt(id)-1));
        return "detail";
    }
    
    @GetMapping("/songs/{id}")
    public String songId(Model model, @PathVariable String id) {
        model.addAttribute("name","Jasmin");
        ArrayList<Song> tmp = getBestSongs();
        model.addAttribute("song",tmp.get(Integer.parseInt(id)-1));
        return "detail_song";
    }
    

    private ArrayList<Movie> getBestMovies(){
        ArrayList<Movie> movies = new ArrayList<>();
        movies.add(new Movie(1,"Il castello errante di Howl","/howl_cover.jpg","Una ragazza stregata trova rifugio nel magico castello di Howl"));
        movies.add(new Movie(2,"La città incantata","/la-citta-incantata.jpg","Chihiro entra in un mondo di spiriti per salvare i suoi genitori"));
        movies.add(new Movie(3,"Il mio vicino Totoro","/47103.jpg","Due sorelle scoprono creature magiche nella campagna giapponese"));
        movies.add(new Movie(4,"La principessa Mononoke","/81qBPvtTxaL._AC_UF894,1000_QL80_.jpg","Un principessa lotta tra natura selvaggia e civiltà distruttrice"));
        movies.add(new Movie(5,"I racconti di Terramare","/locandina.jpg","Un giovane principe affronta caos e oscurità nel regno di Terramare"));
        movies.add(new Movie(6,"Ponyo sulla scogliera","/712ThzmFcbL._AC_UF894,1000_QL80_.jpg","Una pesciolina magica sogna di vivere nel mondo umano"));
        return movies;
    }

    private ArrayList<Song> getBestSongs(){
        ArrayList<Song> songs = new ArrayList<>();
        songs.add(new Song(1,"One Summer's Day","Joe Hisaishi"));
        songs.add(new Song(2,"Merry-Go-Round of Life","Joe Hisaishi"));
        songs.add(new Song(3,"Always With Me","Yumi Kimura"));
        return songs;
    }

}
