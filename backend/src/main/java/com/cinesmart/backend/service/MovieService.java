package com.cinesmart.backend.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.cinesmart.backend.model.Movie;

@Service
public class MovieService {

    private List<Movie> movies = new ArrayList<>();

    public MovieService() {
        // ==================== BOLLYWOOD (HINDI) MOVIES WITH POSTERS ====================
        
        // 2010-2019 Hits
        movies.add(new Movie(1, "3 Idiots", "Comedy,Drama", "Hindi", 2009, 8.4, "Rajkumar Hirani", "Two friends are looking for a lost buddy. On their journey, they encounter differing opinions about what the true meaning of life is.", "https://upload.wikimedia.org/wikipedia/en/thumb/d/df/3_idiots_poster.jpg/220px-3_idiots_poster.jpg"));
        movies.add(new Movie(2, "Dangal", "Action,Drama,Sports", "Hindi", 2016, 8.4, "Nitesh Tiwari", "Former wrestler Mahavir Singh Phogat trains his daughters Geeta and Babita to become world-class wrestlers.", "https://upload.wikimedia.org/wikipedia/en/thumb/9/99/Dangal_Poster.jpg/220px-Dangal_Poster.jpg"));
        movies.add(new Movie(3, "Andhadhun", "Thriller,Crime,Drama", "Hindi", 2018, 8.3, "Ayushmann Khurrana", "A piano player gets embroiled in a murder mystery after witnessing a murder.", "https://upload.wikimedia.org/wikipedia/en/thumb/4/47/Andhadhun_poster.jpg/220px-Andhadhun_poster.jpg"));
        movies.add(new Movie(4, "Stree", "Comedy,Horror", "Hindi", 2018, 7.5, "Amar Kaushik", "Vicky gets embroiled in a mystery when his left-behind friend gets mistaken for a woman who saves men.", "https://upload.wikimedia.org/wikipedia/en/thumb/4/4f/Stree_-_2018_Movie_Poster.jpg/220px-Stree_-_2018_Movie_Poster.jpg"));
        movies.add(new Movie(5, "PK", "Comedy,Drama,SciFi", "Hindi", 2014, 8.1, "Rajkumar Hirani", "An alien on Earth loses the remote device that controls his spaceship.", "https://upload.wikimedia.org/wikipedia/en/thumb/c/c3/PK_poster.jpg/220px-PK_poster.jpg"));
        movies.add(new Movie(6, "Bajrangi Bhaijaan", "Action,Comedy,Drama", "Hindi", 2015, 7.6, "Kabir Khan", "A man helps a lost Pakistani girl find her way back home.", "https://upload.wikimedia.org/wikipedia/en/thumb/d/dd/Bajrangi_Bhaijaan_Poster.jpg/220px-Bajrangi_Bhaijaan_Poster.jpg"));
        movies.add(new Movie(7, "Dilwale Dulhania Le Jayenge", "Drama,Romance", "Hindi", 1995, 8.0, "Aditya Chopra", "When Raj meets Simran in Europe, it isn't love at first sight.", "https://upload.wikimedia.org/wikipedia/en/thumb/8/80/Dilwale_Dulhania_Le_Jayenge_poster.jpg/220px-Dilwale_Dulhania_Le_Jayenge_poster.jpg"));
        movies.add(new Movie(8, "Lagaan", "Drama,Sports,History", "Hindi", 2001, 8.1, "Ashutosh Gowariker", "The people of a village in British India stake their future on a game of cricket.", "https://upload.wikimedia.org/wikipedia/en/thumb/b/b6/Lagaan.jpg/220px-Lagaan.jpg"));
        movies.add(new Movie(9, "Sholay", "Action,Adventure,Comedy", "Hindi", 1975, 8.2, "Ramesh Sippy", "After his family is murdered, a hired criminal assembles a team to avenge their deaths.", "https://upload.wikimedia.org/wikipedia/en/thumb/5/52/Sholay-poster.jpg/220px-Sholay-poster.jpg"));
        movies.add(new Movie(10, "Gully Boy", "Drama,Music", "Hindi", 2019, 7.4, "Zoya Akhtar", "A young man from Mumbai pursues his dream of becoming a rapper.", "https://upload.wikimedia.org/wikipedia/en/thumb/0/07/Gully_Boy_poster.jpg/220px-Gully_Boy_poster.jpg"));
        movies.add(new Movie(11, "Kabir Singh", "Drama,Romance", "Hindi", 2019, 7.1, "Sandeep Reddy Vanga", "A surgeon goes into a downward spiral after his girlfriend gets married.", "https://upload.wikimedia.org/wikipedia/en/thumb/d/dc/Kabir_Singh.jpg/220px-Kabir_Singh.jpg"));
        movies.add(new Movie(12, "Uri: The Surgical Strike", "Action,Drama,History", "Hindi", 2019, 7.8, "Aditya Dhar", "Indian army retaliates after the terrorist attack on a base in Uri.", "https://upload.wikimedia.org/wikipedia/en/thumb/3/3b/URI_-_New_poster.jpg/220px-URI_-_New_poster.jpg"));
        movies.add(new Movie(13, "Kesari", "Action,Drama,History", "Hindi", 2019, 7.4, "Anurag Singh", "The story of the Battle of Saragarhi where 21 Sikh soldiers fought 10,000 Afghans.", "https://upload.wikimedia.org/wikipedia/en/thumb/c/c4/Kesari_poster.jpg/220px-Kesari_poster.jpg"));
        movies.add(new Movie(14, "Chhichhore", "Comedy,Drama", "Hindi", 2019, 8.0, "Nitesh Tiwari", "A group of former college students reunite years later.", "https://upload.wikimedia.org/wikipedia/en/thumb/2/27/Chhichhore_film_poster.jpg/220px-Chhichhore_film_poster.jpg"));
        movies.add(new Movie(15, "Tumbbad", "Horror,Fantasy,Drama", "Hindi", 2018, 8.0, "Anees Bazmee", "A story about the legacy of a cursed kingdom and a mythical treasure.", "https://upload.wikimedia.org/wikipedia/en/thumb/4/41/Tumbbad_poster.jpg/220px-Tumbbad_poster.jpg"));
        movies.add(new Movie(16, "Raazi", "Thriller,Drama,Romance", "Hindi", 2018, 7.8, "Meghna Gulzar", "A Pakistani spy falls in love with her Indian handler.", "https://upload.wikimedia.org/wikipedia/en/thumb/2/2f/Raazi_-_Poster.jpg/220px-Raazi_-_Poster.jpg"));
        movies.add(new Movie(17, "Padmaavat", "Drama,Romance,History", "Hindi", 2018, 7.1, "Sanjay Leela Bhansali", "A Rajput queen defends her honor against a Sultanate invader.", "https://upload.wikimedia.org/wikipedia/en/thumb/7/73/Padmaavat_poster.jpg/220px-Padmaavat_poster.jpg"));
        movies.add(new Movie(18, "Sanju", "Biography,Drama", "Hindi", 2018, 7.7, "Rajkumar Hirani", "The story of Sanjay Dutt's life.", "https://upload.wikimedia.org/wikipedia/en/thumb/8/85/Sanju_poster.jpg/220px-Sanju_poster.jpg"));
        movies.add(new Movie(19, "Simmba", "Action,Comedy,Drama", "Hindi", 2018, 6.1, "Rohit Shetty", "A corrupt police officer turns over a new leaf after a tragic incident.", "https://upload.wikimedia.org/wikipedia/en/thumb/8/82/Simmba_poster.jpg/220px-Simmba_poster.jpg"));
        movies.add(new Movie(20, "Zero", "Drama,Romance,SciFi", "Hindi", 2018, 5.5, "Aanand L. Rai", "A vertically challenged man falls in love with a superstar.", "https://upload.wikimedia.org/wikipedia/en/thumb/e/e6/Zero_official_poster.jpg/220px-Zero_official_poster.jpg"));
        
        // More Bollywood Hits
        movies.add(new Movie(21, "Om Shanti Om", "Drama,Romance,Action", "Hindi", 2007, 7.4, "Farah Khan", "A reincarnated actor seeks revenge for his death.", "https://upload.wikimedia.org/wikipedia/en/thumb/4/41/Om_Shanti_Om.jpg/220px-Om_Shanti_Om.jpg"));
        movies.add(new Movie(22, "Chennai Express", "Action,Comedy,Romance", "Hindi", 2013, 6.0, "Rohit Shetty", "A man embarks on a journey to retrieve his grandfather's ashes.", "https://upload.wikimedia.org/wikipedia/en/thumb/1/1b/Chennai_Express.jpg/220px-Chennai_Express.jpg"));
        movies.add(new Movie(23, "Dhoom 3", "Action,Thriller", "Hindi", 2013, 6.6, "Vijay Krishna Acharya", "A magician seeks revenge against the police who ruined his career.", "https://upload.wikimedia.org/wikipedia/en/thumb/f/f1/Dhoom_3_Film_Poster.jpg/220px-Dhoom_3_Film_Poster.jpg"));
        movies.add(new Movie(24, "Happy New Year", "Action,Comedy,Thriller", "Hindi", 2013, 5.5, "Farah Khan", "A group of criminals plan a heist during a New Year's party.", "https://upload.wikimedia.org/wikipedia/en/thumb/f/f0/Happy_New_Year_Poster_%282014_film%29.jpg/220px-Happy_New_Year_Poster_%282014_film%29.jpg"));
        movies.add(new Movie(25, "Golmaal Again", "Comedy,Drama", "Hindi", 2017, 5.2, "Rohit Shetty", "A group of friends go on a trip to Ooty where they encounter a ghost.", "https://upload.wikimedia.org/wikipedia/en/thumb/4/49/Ajay_Devgn%27s_Golmaal_Again_poster.jpg/220px-Ajay_Devgn%27s_Golmaal_Again_poster.jpg"));
        movies.add(new Movie(26, "Kick", "Action,Comedy,Romance", "Hindi", 2014, 5.7, "Sajid Nadiadwala", "A man becomes a thief to help his love interest.", "https://upload.wikimedia.org/wikipedia/en/thumb/b/b6/Kick_%282014_film%29_Official_release_poster.jpg/220px-Kick_%282014_film%29_Official_release_poster.jpg"));
        movies.add(new Movie(27, "Bang Bang!", "Action,Romance", "Hindi", 2014, 6.0, "Sanjay Leela Bhansali", "A mysterious man helps a woman escape from attackers.", "https://upload.wikimedia.org/wikipedia/en/thumb/9/90/Bang_Bang_%282014_Film%29.jpg/220px-Bang_Bang_%282014_Film%29.jpg"));
        movies.add(new Movie(28, "Race 3", "Action,Thriller", "Hindi", 2018, 3.8, "Remin D'Silva", "A dangerous mission unfolds in the world of crime.", "https://upload.wikimedia.org/wikipedia/en/thumb/8/8a/Race_3_-_Poster.jpg/220px-Race_3_-_Poster.jpg"));
        movies.add(new Movie(29, "Housefull 4", "Comedy,Drama", "Hindi", 2019, 5.2, "Aparas Kundra", "A reincarnation comedy set in two different time periods.", "https://upload.wikimedia.org/wikipedia/en/thumb/3/3c/Housefull_4_poster.jpg/220px-Housefull_4_poster.jpg"));
        movies.add(new Movie(30, "War", "Action,Thriller", "Hindi", 2019, 6.9, "Siddharth Anand", "An Indian spy goes on a mission to stop a terrorist.", "https://upload.wikimedia.org/wikipedia/en/thumb/d/d2/War_%282019_film%29.jpg/220px-War_%282019_film%29.jpg"));
        
        // ==================== TOLLYWOOD (TELUGU) MOVIES ====================
        movies.add(new Movie(31, "RRR", "Action,Drama,History", "Telugu", 2022, 8.0, "S.S. Rajamouli", "A fictitious story about two Indian revolutionaries during the British Raj in 1920.", "https://m.media-amazon.com/images/M/MV5BODM3YWY4NmQtMGExNi00YTdlLWIzZWMtYTU2ZTMwMzE2ZGU5XkEyXkFqcGdeQXVyMTUzMTg1ODkz._V1_.jpg"));
        movies.add(new Movie(32, "Baahubali: The Beginning", "Action,Drama,Fantasy", "Telugu", 2015, 8.1, "S.S. Rajamouli", "In ancient India, an adventurer becomes involved in a decades-old feud.", "https://m.media-amazon.com/images/M/MV5CMTgxZDNhZGQtMWYwMy00MTY5LWJiZDUtNTk2OTI4ZTZkMzE2XkEyXkFqcGdeQXVyNzkwMjQ5NzM@._V1_.jpg"));
        movies.add(new Movie(33, "Baahubali 2: The Conclusion", "Action,Drama,Fantasy", "Telugu", 2017, 8.2, "S.S. Rajamouli", "After learning about his heritage, Shiva begins to question his past.", "https://m.media-amazon.com/images/M/MV5BZWJhYjM2M2MtNTMyZC00MTA4LThiMjUtZjdkNWUxYzNjYWU2XkEyXkFqcGdeQXVyNzkwMjQ5NzM@._V1_.jpg"));
        movies.add(new Movie(34, "Pushpa: The Rise", "Action,Drama,Thriller", "Telugu", 2021, 7.6, "Sukumar", "A laborer rises to become a powerful figure in the red sanders smuggling racket.", "https://upload.wikimedia.org/wikipedia/en/thumb/4/4f/Pushpa_Poster.jpg/220px-Pushpa_Poster.jpg"));
        movies.add(new Movie(35, "Arjun Reddy", "Drama,Romance", "Telugu", 2017, 8.2, "Sandeep Reddy Vanga", "A short-tempered medical college student goes into a downward spiral.", "https://upload.wikimedia.org/wikipedia/en/thumb/5/52/Arjun_Reddy_Poster.jpg/220px-Arjun_Reddy_Poster.jpg"));
        movies.add(new Movie(36, "Eega", "Comedy,Fantasy,SciFi", "Telugu", 2012, 7.8, "S.S. Rajamouli", "A man is killed by a gangster but is reincarnated as a housefly.", "https://upload.wikimedia.org/wikipedia/en/thumb/5/51/Eega_poster.jpg/220px-Eega_poster.jpg"));
        movies.add(new Movie(37, "Magadheera", "Action,Romance,Fantasy", "Telugu", 2009, 7.5, "S.S. Rajamouli", "A warrior in 1600s dies but is reborn in present-day India.", "https://upload.wikimedia.org/wikipedia/en/thumb/a/a2/Magadheera_Poster.jpg/220px-Magadheera_Poster.jpg"));
        movies.add(new Movie(38, "Ala Vaikunthapurramuloo", "Action,Drama,Comedy", "Telugu", 2020, 7.5, "Trivikram Srinivas", "A son switches places with his lookalike from a wealthy family.", "https://upload.wikimedia.org/wikipedia/en/thumb/4/4f/Ala_Vaikunthapurramuloo_Poster.jpg/220px-Ala_Vaikunthapurramuloo_Poster.jpg"));
        movies.add(new Movie(39, "Sita Ramam", "Drama,Romance", "Telugu", 2022, 8.6, "Hanu Raghavapudi", "A soldier's love story that spans years and continents.", "https://upload.wikimedia.org/wikipedia/en/thumb/c/cb/Sita_Ramam_Poster.jpg/220px-Sita_Ramam_Poster.jpg"));
        movies.add(new Movie(40, "Maharshi", "Action,Drama", "Telugu", 2019, 7.1, "Vamshi Paidipally", "A successful businessman returns to his village to fulfill a promise.", "https://upload.wikimedia.org/wikipedia/en/thumb/5/5c/Maharshi_poster.jpg/220px-Maharshi_poster.jpg"));
        movies.add(new Movie(41, "Rangasthalam", "Action,Drama", "Telugu", 2018, 7.7, "Sukumar", "A village elder seeks revenge against a powerful landlord.", "https://upload.wikimedia.org/wikipedia/en/thumb/2/20/Rangasthalam_Poster.jpg/220px-Rangasthalam_Poster.jpg"));
        movies.add(new Movie(42, "Fidaa", "Drama,Romance", "Telugu", 2017, 7.2, "Sekhar Kammula", "A woman falls in love with a man from another country.", "https://upload.wikimedia.org/wikipedia/en/thumb/d/d7/Fidaa_Poster.jpg/220px-Fidaa_Poster.jpg"));
        movies.add(new Movie(43, "Geetha Govindam", "Drama,Romance", "Telugu", 2018, 7.6, "Parasuram", "A woman meets her college crush after years and they fall in love.", "https://upload.wikimedia.org/wikipedia/en/thumb/3/36/Geetha_Govindam_Poster.jpg/220px-Geetha_Govindam_Poster.jpg"));
        movies.add(new Movie(44, "Jersey", "Drama,Sports", "Telugu", 2022, 7.4, "Gowtam Tiwari", "A former cricket player decides to coach a struggling cricket team.", "https://upload.wikimedia.org/wikipedia/en/thumb/f/ff/Jersey_2022_Poster.jpg/220px-Jersey_2022_Poster.jpg"));
        movies.add(new Movie(45, "Hi Nanna", "Drama,Romance", "Telugu", 2023, 8.2, "Shouryuv", "A father tries to find love for his daughter.", "https://upload.wikimedia.org/wikipedia/en/thumb/9/9e/Hi_Nanna_Poster.jpg/220px-Hi_Nanna_Poster.jpg"));
        
        // ==================== KANNADA MOVIES ====================
        movies.add(new Movie(46, "KGF: Chapter 1", "Action,Drama,Thriller", "Kannada", 2018, 8.2, "Prashanth Neel", "In the 1970s, a gangster named Rocky emerges from the slums of Kolar Gold Fields.", "https://upload.wikimedia.org/wikipedia/en/thumb/4/48/KGF_Poster.jpg/220px-KGF_Poster.jpg"));
        movies.add(new Movie(47, "KGF: Chapter 2", "Action,Drama,Thriller", "Kannada", 2022, 8.4, "Prashanth Neel", "The sequel to KGF Chapter 1 continues the story of Rocky.", "https://upload.wikimedia.org/wikipedia/en/thumb/2/2b/KGF_Chapter_2_Poster.jpg/220px-KGF_Chapter_2_Poster.jpg"));
        movies.add(new Movie(48, "Kantara", "Action,Adventure,Thriller", "Kannada", 2022, 8.3, "Rishab Shetty", "A folk tale intertwined with a conflict between villagers and a mythical creature.", "https://upload.wikimedia.org/wikipedia/en/thumb/f/f3/Kantara_Poster.jpg/220px-Kantara_Poster.jpg"));
        
        // ==================== TAMIL MOVIES ====================
        movies.add(new Movie(49, "Vikram", "Action,Thriller,Crime", "Tamil", 2022, 7.8, "Lokesh Kanagaraj", "A special investigator solves a murder case.", "https://upload.wikimedia.org/wikipedia/en/thumb/4/48/Vikram_Poster.jpg/220px-Vikram_Poster.jpg"));
        movies.add(new Movie(50, "Master", "Action,Drama,Thriller", "Tamil", 2021, 7.6, "Lokesh Kanagaraj", "A professor becomes the warden of a juvenile reform home.", "https://upload.wikimedia.org/wikipedia/en/thumb/c/cb/Master_Poster.jpg/220px-Master_Poster.jpg"));
        movies.add(new Movie(51, "Jailer", "Action,Comedy,Thriller", "Tamil", 2023, 7.0, "Nelson Dilipkumar", "A retired police commissioner enlists help to take down a criminal syndicate.", "https://upload.wikimedia.org/wikipedia/en/thumb/2/26/Jailer_Poster.jpg/220px-Jailer_Poster.jpg"));
        movies.add(new Movie(52, "Beast", "Action,Comedy,Thriller", "Tamil", 2022, 6.8, "Nelson Dilipkumar", "A former RAW agent is trapped in a shopping mall with terrorists.", "https://upload.wikimedia.org/wikipedia/en/thumb/9/92/Beast_Poster.jpg/220px-Beast_Poster.jpg"));
        movies.add(new Movie(53, "Ponniyin Selvan: I", "Action,Drama,History", "Tamil", 2022, 7.6, "Mani Ratnam", "A story about the early years of Arulmozhivarman.", "https://upload.wikimedia.org/wikipedia/en/thumb/5/51/Ponniyin_Selvan_Poster.jpg/220px-Ponniyin_Selvan_Poster.jpg"));
        movies.add(new Movie(54, "Vikram Vedha", "Action,Crime,Thriller", "Tamil", 2017, 7.6, "Pushkar Gayatri", "A policeman encounters a mysterious gangster.", "https://upload.wikimedia.org/wikipedia/en/thumb/8/87/Vikram_Vedha_Poster.jpg/220px-Vikram_Vedha_Poster.jpg"));
        movies.add(new Movie(55, "Ghajini", "Action,Thriller,Romance", "Tamil", 2008, 8.0, "A.R. Murugadoss", "A man with short-term memory loss attempts to find his killer.", "https://upload.wikimedia.org/wikipedia/en/thumb/2/2b/Ghajini_Tamil_Poster.jpg/220px-Ghajini_Tamil_Poster.jpg"));
        movies.add(new Movie(56, "Enthiran", "Action,SciFi,Thriller", "Tamil", 2010, 7.1, "Shankar", "A scientist creates a robot that goes out of control.", "https://upload.wikimedia.org/wikipedia/en/thumb/1/10/Enthiran_poster.jpg/220px-Enthiran_poster.jpg"));
        movies.add(new Movie(57, "2.0", "Action,SciFi,Thriller", "Tamil", 2018, 6.1, "Shankar", "The sequel to Enthiran, where the robot returns as a superhero.", "https://upload.wikimedia.org/wikipedia/en/thumb/4/42/2.0_poster.jpg/220px-2.0_poster.jpg"));
        movies.add(new Movie(58, "Theri", "Action,Thriller", "Tamil", 2016, 7.2, "A.R. Murugadoss", "A policeman fights against a criminal who killed his family.", "https://upload.wikimedia.org/wikipedia/en/thumb/3/3e/Theri_poster.jpg/220px-Theri_poster.jpg"));
        movies.add(new Movie(59, "Mersal", "Action,Drama,Thriller", "Tamil", 2017, 7.6, "Atlee", "A doctor fights against a medical mafia.", "https://upload.wikimedia.org/wikipedia/en/thumb/9/94/Mersal_Poster.jpg/220px-Mersal_Poster.jpg"));
        movies.add(new Movie(60, "Mookuthi Amman", "Comedy,Fantasy", "Tamil", 2020, 7.1, "Mari Selvaraj", "A man brings a goddess home to help his village.", "https://upload.wikimedia.org/wikipedia/en/thumb/e/e1/Mookuthi_Amman_Poster.jpg/220px-Mookuthi_Amman_Poster.jpg"));
        
        // ==================== HOLLYWOOD MOVIES ====================
        movies.add(new Movie(61, "Inception", "SciFi,Action,Thriller", "English", 2010, 8.8, "Christopher Nolan", "A thief who steals corporate secrets through dream-sharing technology.", "https://upload.wikimedia.org/wikipedia/en/thumb/1/1a/Inception_%28film%29.jpg/220px-Inception_%28film%29.jpg"));
        movies.add(new Movie(62, "Interstellar", "SciFi,Drama,Adventure", "English", 2014, 8.6, "Christopher Nolan", "A team of explorers travel through a wormhole in space.", "https://upload.wikimedia.org/wikipedia/en/thumb/b/bc/Interstellar_%28film%29.jpg/220px-Interstellar_%28film%29.jpg"));
        movies.add(new Movie(63, "The Dark Knight", "Action,Crime,Drama", "English", 2008, 9.0, "Christopher Nolan", "When the Joker wreaks havoc on Gotham, Batman must fight injustice.", "https://upload.wikimedia.org/wikipedia/en/thumb/1/17/The_Dark_Knight_%28film%29.jpg/220px-The_Dark_Knight_%28film%29.jpg"));
        movies.add(new Movie(64, "Avatar", "Action,SciFi,Fantasy", "English", 2009, 7.9, "James Cameron", "A paraplegic Marine dispatched to the moon Pandora.", "https://upload.wikimedia.org/wikipedia/en/thumb/6/6f/Avatar_%282009_film%29.jpg/220px-Avatar_%282009_film%29.jpg"));
        movies.add(new Movie(65, "Avengers: Endgame", "Action,SciFi,Adventure", "English", 2019, 8.4, "Anthony Russo", "The Avengers assemble once more to reverse Thanos' actions.", "https://upload.wikimedia.org/wikipedia/en/thumb/0/0b/Avengers_Endgame_poster.jpg/220px-Avengers_Endgame_poster.jpg"));
        movies.add(new Movie(66, "Titanic", "Drama,Romance", "English", 1997, 7.9, "James Cameron", "A young aristocrat and a poor artist fall in love aboard the Titanic.", "https://upload.wikimedia.org/wikipedia/en/thumb/2/22/Titanic_%281997_film%29.jpg/220px-Titanic_%281997_film%29.jpg"));
        movies.add(new Movie(67, "The Shawshank Redemption", "Drama,Crime", "English", 1994, 9.3, "Frank Darabont", "Two imprisoned men bond over a number of years.", "https://upload.wikimedia.org/wikipedia/en/thumb/9/91/The_Shawshank_Redemption_%281994%29.jpg/220px-The_Shawshank_Redemption_%281994%29.jpg"));
        movies.add(new Movie(68, "The Godfather", "Crime,Drama", "English", 1972, 9.2, "Francis Ford Coppola", "The aging patriarch of an organized crime dynasty transfers control.", "https://upload.wikimedia.org/wikipedia/en/thumb/4/41/The_Godfather_%28film%29.jpg/220px-The_Godfather_%28film%29.jpg"));
        movies.add(new Movie(69, "Pulp Fiction", "Crime,Drama", "English", 1994, 8.9, "Quentin Tarantino", "The lives of two mob hitmen, a boxer, and a gangster intertwine.", "https://upload.wikimedia.org/wikipedia/en/thumb/8/83/Pulp_Fiction_%281994_film%29.jpg/220px-Pulp_Fiction_%281994_film%29.jpg"));
        movies.add(new Movie(70, "Forrest Gump", "Drama,Romance", "English", 1994, 8.8, "Robert Zemeckis", "The life of a man who witnessed historical events.", "https://upload.wikimedia.org/wikipedia/en/thumb/a/a1/Forrest_Gump_%28movie%29.jpg/220px-Forrest_Gump_%28movie%29.jpg"));
        movies.add(new Movie(71, "The Matrix", "Action,SciFi", "English", 1999, 8.7, "Lana Wachowski", "A computer hacker learns about the true nature of reality.", "https://upload.wikimedia.org/wikipedia/en/thumb/c/c1/The_Matrix_poster.jpg/220px-The_Matrix_poster.jpg"));
        movies.add(new Movie(72, "Fight Club", "Drama,Thriller", "English", 1999, 8.8, "David Fincher", "An insomniac office worker forms an underground fight club.", "https://upload.wikimedia.org/wikipedia/en/thumb/7/7c/Fight_Club_poster.jpg/220px-Fight_Club_poster.jpg"));
        movies.add(new Movie(73, "Joker", "Crime,Drama,Thriller", "English", 2019, 8.4, "Todd Phillips", "A mentally troubled comedian becomes the Joker.", "https://upload.wikimedia.org/wikipedia/en/thumb/b/bc/Joker_%28film%29.jpg/220px-Joker_%28film%29.jpg"));
        movies.add(new Movie(74, "Parasite", "Thriller,Drama,Comedy", "Korean", 2019, 8.5, "Bong Joon-ho", "Greed and class discrimination threaten a wealthy family.", "https://upload.wikimedia.org/wikipedia/en/thumb/c/c4/Parasite_%282019_film%29.jpg/220px-Parasite_%282019_film%29.jpg"));
        movies.add(new Movie(75, "Spider-Man: No Way Home", "Action,Adventure,Fantasy", "English", 2021, 8.2, "Jon Watts", "Spider-Man's identity is revealed.", "https://upload.wikimedia.org/wikipedia/en/thumb/0/00/Spider-Man_No_Way_Home_poster.jpg/220px-Spider-Man_No_Way_Home_poster.jpg"));
        movies.add(new Movie(76, "Dune", "Action,Adventure,Drama", "English", 2021, 8.0, "Denis Villeneuve", "Feature adaptation of Frank Herbert's science fiction novel.", "https://upload.wikimedia.org/wikipedia/en/thumb/4/4d/Dune_%282021_film%29.jpg/220px-Dune_%282021_film%29.jpg"));
        movies.add(new Movie(77, "The Dark Knight Rises", "Action,Crime,Drama", "English", 2012, 8.4, "Christopher Nolan", "Eight years after the Joker's reign, Batman returns.", "https://upload.wikimedia.org/wikipedia/en/thumb/7/7a/The_Dark_Knight_Rises.jpg/220px-The_Dark_Knight_Rises.jpg"));
        movies.add(new Movie(78, "Coco", "Animation,Adventure,Family", "English", 2017, 8.4, "Lee Unkrich", "A boy enters the Land of the Dead.", "https://upload.wikimedia.org/wikipedia/en/thumb/9/98/Coco_%282017_film%29.jpg/220px-Coco_%282017_film%29.jpg"));
        movies.add(new Movie(79, "Frozen", "Animation,Adventure,Comedy", "English", 2013, 7.4, "Chris Buck", "Anna teams up with Kristoff to find her sister Elsa.", "https://upload.wikimedia.org/wikipedia/en/thumb/e/e8/Frozen_%282013_film%29.jpg/220px-Frozen_%282013_film%29.jpg"));
        movies.add(new Movie(80, "The Lion King", "Animation,Adventure,Drama", "English", 1994, 8.5, "Roger Allers", "A lion prince is betrayed and exiled.", "https://upload.wikimedia.org/wikipedia/en/thumb/b/bc/The_Lion_King_%281994_film%29.jpg/220px-The_Lion_King_%281994_film%29.jpg"));
        
        // More Bollywood Classics
        movies.add(new Movie(81, "M.S. Dhoni: The Untold Story", "Drama,Sports,Biography", "Hindi", 2016, 7.8, "Neeraj Pandey", "The untold story of Mahendra Singh Dhoni.", "https://upload.wikimedia.org/wikipedia/en/thumb/3/33/M.S._Dhoni_-_The_Untold_Story_poster.jpg/220px-M.S._Dhoni_-_The_Untold_Story_poster.jpg"));
        movies.add(new Movie(82, "Queen", "Adventure,Comedy,Drama", "Hindi", 2014, 8.2, "Vikas Bahl", "A girl goes on her honeymoon alone after her wedding gets canceled.", "https://upload.wikimedia.org/wikipedia/en/thumb/4/45/QueenMoviePoster7thMarch.jpg/220px-QueenMoviePoster7thMarch.jpg"));
        movies.add(new Movie(83, "Zindagi Na Milegi Dobara", "Adventure,Comedy,Drama", "Hindi", 2011, 8.2, "Zoya Akhtar", "Three friends go on a road trip to Spain.", "https://upload.wikimedia.org/wikipedia/en/thumb/1/17/Zindagi_Na_Milegi_Dobara.jpg/220px-Zindagi_Na_Milegi_Dobara.jpg"));
        movies.add(new Movie(84, "Drishyam", "Thriller,Crime,Drama", "Hindi", 2015, 8.2, "Nishikant Kamat", "A man tries to protect his family.", "https://upload.wikimedia.org/wikipedia/en/thumb/8/8a/Drishyam_2015_film.jpg/220px-Drishyam_2015_film.jpg"));
        movies.add(new Movie(85, "Drishyam 2", "Thriller,Crime,Drama", "Hindi", 2021, 8.3, "Abhishek Pathak", "Years after Drishyam, a new case threatens to expose the truth.", "https://upload.wikimedia.org/wikipedia/en/thumb/3/31/Drishyam_2_poster.jpg/220px-Drishyam_2_poster.jpg"));
        movies.add(new Movie(86, "Bhaag Milkha Bhaag", "Biography,Drama,Sports", "Hindi", 2013, 8.2, "Rakeysh Omprakash Mehra", "The story of Milkha Singh.", "https://upload.wikimedia.org/wikipedia/en/thumb/4/42/Bhaag_Milkha_Bhaag_poster.jpg/220px-Bhaag_Milkha_Bhaag_poster.jpg"));
        movies.add(new Movie(87, "Talvar", "Thriller,Drama", "Hindi", 2015, 8.0, "Meghna Gulzar", "A murder investigation takes unexpected turns.", "https://upload.wikimedia.org/wikipedia/en/thumb/9/91/TalvarFilmPoster.jpg/220px-TalvarFilmPoster.jpg"));
        movies.add(new Movie(88, "Neerja", "Thriller,Drama", "Hindi", 2016, 7.8, "Ram Madhvani", "The story of a flight attendant who saved passengers.", "https://upload.wikimedia.org/wikipedia/en/thumb/a/aa/Neerja_Poster.jpg/220px-Neerja_Poster.jpg"));
        movies.add(new Movie(89, "Pink", "Thriller,Drama", "Hindi", 2016, 8.2, "Aniruddha Roy Chowdhury", "Three women fight for their dignity.", "https://upload.wikimedia.org/wikipedia/en/thumb/a/ae/Pinkmovieposter.jpg/220px-Pinkmovieposter.jpg"));
        movies.add(new Movie(90, "Badhaai Ho", "Comedy,Drama", "Hindi", 2018, 7.1, "Amit Sharma", "A middle-aged couple deals with an unexpected pregnancy.", "https://upload.wikimedia.org/wikipedia/en/thumb/f/f5/Badhaai_Ho_Official_Poster.jpg/220px-Badhaai_Ho_Official_Poster.jpg"));
        
        // More Bollywood Comedies & Dramas
        movies.add(new Movie(91, "Housefull", "Comedy,Drama", "Hindi", 2010, 5.8, "Sajid Khan", "A case of mistaken identity leads to chaos.", "https://upload.wikimedia.org/wikipedia/en/thumb/3/32/Housefull_Poster.jpg/220px-Housefull_Poster.jpg"));
        movies.add(new Movie(92, "Welcome", "Comedy,Drama", "Hindi", 2007, 6.3, "Anees Bazmee", "Two criminals hide in a haunted house.", "https://upload.wikimedia.org/wikipedia/en/thumb/f/f4/Welcome_poster_2007.jpg/220px-Welcome_poster_2007.jpg"));
        movies.add(new Movie(93, "Golmaal", "Comedy", "Hindi", 2006, 6.1, "Rohit Shetty", "A group of friends get into hilarious situations.", "https://upload.wikimedia.org/wikipedia/en/thumb/b/b4/Golmaal-Fun_Unlimited.jpg/220px-Golmaal-Fun_Unlimited.jpg"));
        movies.add(new Movie(94, "Bhool Bhulaiyaa", "Comedy,Horror", "Hindi", 2007, 6.3, "Priyadarshan", "A psychiatrist deals with a ghostly presence.", "https://upload.wikimedia.org/wikipedia/en/thumb/6/6f/Bhool_bhulaiyaa.jpg/220px-Bhool_bhulaiyaa.jpg"));
        movies.add(new Movie(95, "Kaho Naa... Pyaar Hai", "Comedy,Drama,Romance", "Hindi", 2000, 6.8, "Rakesh Roshan", "A man is mistaken for a murdered pop star.", "https://upload.wikimedia.org/wikipedia/en/thumb/1/14/Kaho_Naa_Pyaar_Hai_Poster.jpg/220px-Kaho_Naa_Pyaar_Hai_Poster.jpg"));
        movies.add(new Movie(96, "Hum Aapke Hain Koun..!", "Comedy,Drama,Musical", "Hindi", 1994, 7.1, "Sooraj R. Barjatya", "A man falls in love with a woman from a different social class.", "https://upload.wikimedia.org/wikipedia/en/thumb/9/96/Hum_Aapke_Hain_Koun_Poster.jpg/220px-Hum_Aapke_Hain_Koun_Poster.jpg"));
        movies.add(new Movie(97, "Dilwale", "Action,Comedy,Drama", "Hindi", 2015, 5.6, "Rohit Shetty", "Two people from rival families fall in love.", "https://upload.wikimedia.org/wikipedia/en/thumb/d/df/Dilwale.jpg/220px-Dilwale.jpg"));
        movies.add(new Movie(98, "Maine Pyaar Kiya", "Drama,Romance", "Hindi", 1989, 7.5, "Sooraj R. Barjatya", "A love story between a rich girl and a poor boy.", "https://upload.wikimedia.org/wikipedia/en/thumb/d/d1/Maine_Pyaar_Kiya_Poster.jpg/220px-Maine_Pyaar_Kiya_Poster.jpg"));
        
        // 2023 Releases
        movies.add(new Movie(99, "Jawan", "Action,Thriller", "Hindi", 2023, 7.5, "Atlee", "A man embarks on a mission to save the world.", "https://upload.wikimedia.org/wikipedia/en/thumb/f/fb/Jawan_poster.jpg/220px-Jawan_poster.jpg"));
        movies.add(new Movie(100, "Pathaan", "Action,Thriller", "Hindi", 2023, 7.8, "Siddharth Anand", "An Indian spy goes on a mission to stop a terrorist.", "https://upload.wikimedia.org/wikipedia/en/thumb/0/00/Pathaan_poster.jpg/220px-Pathaan_poster.jpg"));
        movies.add(new Movie(101, "Animal", "Action,Drama", "Hindi", 2023, 7.6, "Sandeep Reddy Vanga", "A son deals with his father's complex legacy.", "https://upload.wikimedia.org/wikipedia/en/thumb/1/17/Animal_film_poster.jpg/220px-Animal_film_poster.jpg"));
        movies.add(new Movie(102, "Dunki", "Comedy,Drama", "Hindi", 2023, 7.3, "Rajkumar Hirani", "Friends embark on a dangerous journey.", "https://upload.wikimedia.org/wikipedia/en/thumb/8/8f/Dunki_poster.jpg/220px-Dunki_poster.jpg"));
        movies.add(new Movie(103, "Salaar", "Action,Thriller", "Telugu", 2023, 7.5, "Prashanth Neel", "A action-packed drama about a vigilante.", "https://upload.wikimedia.org/wikipedia/en/thumb/f/fc/Salaar_Poster.jpg/220px-Salaar_Poster.jpg"));
        
        // More Hollywood
        movies.add(new Movie(104, "The Avengers", "Action,SciFi,Adventure", "English", 2012, 8.0, "Joss Whedon", "Earth's mightiest heroes must come together.", "https://upload.wikimedia.org/wikipedia/en/thumb/f/f9/The_Avengers_poster.jpg/220px-The_Avengers_poster.jpg"));
        movies.add(new Movie(105, "Iron Man", "Action,SciFi,Adventure", "English", 2008, 7.9, "Jon Favreau", "After being held captive, billionaire Tony Stark creates a suit.", "https://upload.wikimedia.org/wikipedia/en/thumb/c/c1/Iron_Man_%282008_film%29.jpg/220px-Iron_Man_%282008_film%29.jpg"));
        movies.add(new Movie(106, "Thor: Ragnarok", "Action,Adventure,Comedy", "English", 2017, 7.9, "Taika Waititi", "Imprisoned on the planet Sakaar, Thor must race against time.", "https://upload.wikimedia.org/wikipedia/en/thumb/5/53/Thor_Ragnarok_poster.jpg/220px-Thor_Ragnarok_poster.jpg"));
        movies.add(new Movie(107, "Guardians of the Galaxy", "Action,Adventure,Comedy", "English", 2014, 8.0, "James Gunn", "A group of intergalactic criminals must stop a fanatical warrior.", "https://upload.wikimedia.org/wikipedia/en/thumb/b/bc/Guardians_of_the_Galaxy_%28film%29_poster.jpg/220px-Guardians_of_the_Galaxy_%28film%29_poster.jpg"));
        movies.add(new Movie(108, "Black Panther", "Action,Adventure,SciFi", "English", 2018, 7.3, "Ryan Coogler", "T'Challa returns home to take his rightful place as king of Wakanda.", "https://upload.wikimedia.org/wikipedia/en/thumb/8/8c/Black_Panther_%28film%29_poster.jpg/220px-Black_Panther_%28film%29_poster.jpg"));
        movies.add(new Movie(109, "Doctor Strange", "Action,Adventure,Fantasy", "English", 2016, 7.5, "Scott Derrickson", "A former neurosurgeon embarks on a journey of healing.", "https://upload.wikimedia.org/wikipedia/en/thumb/4/8d/Doctor_Strange_poster.jpg/220px-Doctor_Strange_poster.jpg"));
        movies.add(new Movie(110, "The Conjuring", "Horror,Thriller,Mystery", "English", 2013, 7.5, "James Wan", "Paranormal investigators Ed and Lorraine Warren help a family.", "https://upload.wikimedia.org/wikipedia/en/thumb/0/0e/The_Conjuring_poster.jpg/220px-The_Conjuring_poster.jpg"));
    }

    // SEARCH FUNCTION - Enhanced with more fields
    public List<Movie> search(String query) {
        String lowerQuery = query.toLowerCase();
        return movies.stream()
                .filter(m -> m.getTitle().toLowerCase().contains(lowerQuery)
                        || m.getGenre().toLowerCase().contains(lowerQuery)
                        || m.getLanguage().toLowerCase().contains(lowerQuery)
                        || m.getDirector().toLowerCase().contains(lowerQuery)
                        || String.valueOf(m.getYear()).contains(lowerQuery))
                .collect(Collectors.toList());
    }

    // AI/ML RECOMMENDATION USING COSINE SIMILARITY - Enhanced
    public List<Movie> recommend(int id) {
        Movie selected = movies.stream()
                .filter(m -> m.getId() == id)
                .findFirst()
                .orElse(null);

        if (selected == null) return Collections.emptyList();

        Map<Movie, Double> similarityMap = new HashMap<>();

        for (Movie movie : movies) {
            if (movie.getId() != id) {
                // Enhanced similarity with multiple factors
                double genreSim = cosineSimilarity(selected.getGenre(), movie.getGenre());
                double langSim = selected.getLanguage().equals(movie.getLanguage()) ? 1.0 : 0.0;
                double directorSim = selected.getDirector().equals(movie.getDirector()) ? 0.5 : 0.0;
                double yearSim = Math.abs(selected.getYear() - movie.getYear()) <= 5 ? 0.3 : 0.0;
                
                // Weighted combined score
                double score = (genreSim * 0.5) + (langSim * 0.25) + (directorSim * 0.15) + (yearSim * 0.1);
                
                similarityMap.put(movie, score);
            }
        }

        return similarityMap.entrySet().stream()
                .sorted(Map.Entry.<Movie, Double>comparingByValue().reversed())
                .limit(10)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    // Get movies by genre
    public List<Movie> getByGenre(String genre) {
        return movies.stream()
                .filter(m -> m.getGenre().toLowerCase().contains(genre.toLowerCase()))
                .collect(Collectors.toList());
    }

    // Get movies by language
    public List<Movie> getByLanguage(String language) {
        return movies.stream()
                .filter(m -> m.getLanguage().equalsIgnoreCase(language))
                .collect(Collectors.toList());
    }

    // Get top rated movies
    public List<Movie> getTopRated() {
        return movies.stream()
                .sorted((m1, m2) -> Double.compare(m2.getRating(), m1.getRating()))
                .limit(20)
                .collect(Collectors.toList());
    }

    // Get recent movies
    public List<Movie> getRecentMovies() {
        return movies.stream()
                .sorted((m1, m2) -> Integer.compare(m2.getYear(), m1.getYear()))
                .limit(20)
                .collect(Collectors.toList());
    }

    // COSINE SIMILARITY FUNCTION
    private double cosineSimilarity(String text1, String text2) {
        Map<String, Integer> freq1 = wordFrequency(text1);
        Map<String, Integer> freq2 = wordFrequency(text2);

        Set<String> allWords = new HashSet<>();
        allWords.addAll(freq1.keySet());
        allWords.addAll(freq2.keySet());

        double dotProduct = 0.0;
        double magnitude1 = 0.0;
        double magnitude2 = 0.0;

        for (String word : allWords) {
            int val1 = freq1.getOrDefault(word, 0);
            int val2 = freq2.getOrDefault(word, 0);

            dotProduct += val1 * val2;
            magnitude1 += val1 * val1;
            magnitude2 += val2 * val2;
        }

        magnitude1 = Math.sqrt(magnitude1);
        magnitude2 = Math.sqrt(magnitude2);

        if (magnitude1 == 0 || magnitude2 == 0) return 0.0;

        return dotProduct / (magnitude1 * magnitude2);
    }

    // WORD FREQUENCY
    private Map<String, Integer> wordFrequency(String text) {
        Map<String, Integer> map = new HashMap<>();
        if (text == null) return map;
        
        for (String word : text.toLowerCase().split("[,\\s]+")) {
            if (!word.isEmpty()) {
                map.put(word, map.getOrDefault(word, 0) + 1);
            }
        }
        return map;
    }

    // Get all movies
    public List<Movie> getAllMovies() {
        return movies;
    }
}
