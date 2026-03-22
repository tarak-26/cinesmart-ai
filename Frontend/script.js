/* ==================== CINESMART - MOVIE SEARCH APP ==================== */

var ALL_MOVIES = [];
var currentMovie = null;

// Movie database with real poster URLs
var FALLBACK_MOVIES = [
    { id: 1, title: "3 Idiots", genre: "Comedy,Drama", language: "Hindi", year: 2009, rating: 8.4, director: "Rajkumar Hirani", description: "Two friends are looking for a lost buddy.", posterUrl: "https://image.tmdb.org/t/p/original/66A9MqXOyVFCssoloscw79z8Tew.jpg" },
    { id: 2, title: "Dangal", genre: "Action,Drama,Sports", language: "Hindi", year: 2016, rating: 8.4, director: "Nitesh Tiwari", description: "Former wrestler Mahavir Singh Phogat trains his daughters.", posterUrl: "https://www.themoviedb.org/t/p/original/lHd3W8E5aKoki9pDP7tN7yEh3c0.jpg" },
    { id: 3, title: "Andhadhun", genre: "Thriller,Crime,Drama", language: "Hindi", year: 2018, rating: 8.3, director: "Ayushmann Khurrana", description: "A piano player gets embroiled in a murder mystery.", posterUrl: "https://mir-s3-cdn-cf.behance.net/project_modules/fs/96245c69898165.5b96482709d56.jpg" },
    { id: 4, title: "Stree", genre: "Comedy,Horror", language: "Hindi", year: 2018, rating: 7.5, director: "Amar Kaushik", description: "Vicky gets embroiled in a mystery.", posterUrl: "https://image.tmdb.org/t/p/w1280/vkbSB8U9uPN18ssXCf8taetBae.jpg" },
    { id: 5, title: "PK", genre: "Comedy,Drama,SciFi", language: "Hindi", year: 2014, rating: 8.1, director: "Rajkumar Hirani", description: "An alien on Earth loses the remote device.", posterUrl: "https://wallpaperaccess.com/full/10391538.jpg" },
    { id: 6, title: "Bajrangi Bhaijaan", genre: "Action,Comedy,Drama", language: "Hindi", year: 2015, rating: 7.6, director: "Kabir Khan", description: "A man helps a lost Pakistani girl find her way back home.", posterUrl: "https://images.ottplay.com/images/bajrangi-bhaijaan-486.jpg" },
    { id: 7, title: "Dilwale Dulhania Le Jayenge", genre: "Drama,Romance", language: "Hindi", year: 1995, rating: 8.0, director: "Aditya Chopra", description: "When Raj meets Simran in Europe.", posterUrl: "https://resizing.flixster.com/-XZAfHZM39UwaGJIFWKAE8fS0ak=/v3/t/assets/p25126_v_h9_ac.jpg" },
    { id: 8, title: "Lagaan", genre: "Drama,Sports,History", language: "Hindi", year: 2001, rating: 8.1, director: "Ashutosh Gowariker", description: "The people of a village stake their future on cricket.", posterUrl: "https://3.bp.blogspot.com/-ijykQK1a7nA/Tfk8KftomNI/AAAAAAAAAs4/KahvwWg6dW8/s1600/lagaan.jpg" },
    { id: 9, title: "Sholay", genre: "Action,Adventure,Comedy", language: "Hindi", year: 1975, rating: 8.2, director: "Ramesh Sippy", description: "A hired criminal assembles a team to avenge deaths.", posterUrl: "https://tse4.mm.bing.net/th/id/OIP.RA_Nuomj7-gJ1CBtorUT7QHaEK?pid=Api&P=0&h=180" },
    { id: 10, title: "Gully Boy", genre: "Drama,Music", language: "Hindi", year: 2019, rating: 7.4, director: "Zoya Akhtar", description: "A young man pursues his dream of becoming a rapper.", posterUrl: "https://resize.indiatvnews.com/en/resize/newbucket/1200_-/2019/02/1546595622-ranveer-singh-alia-bhatt-gully-boy-1550115592.jpg" },
    { id: 31, title: "RRR", genre: "Action,Drama,History", language: "Telugu", year: 2022, rating: 8.0, director: "S.S. Rajamouli", description: "A fictitious story about two Indian revolutionaries.", posterUrl: "https://m.media-amazon.com/images/M/MV5BYzEyZGY5YjAtZDg5Mi00MjljLWFlMzEtNTc3ZjUxMzM1MDJmXkEyXkFqcGdeQXVyODAzNzAwOTU@._V1_FMjpg_UY2509_.jpg" },
    { id: 32, title: "Baahubali: The Beginning", genre: "Action,Drama,Fantasy", language: "Telugu", year: 2015, rating: 8.1, director: "S.S. Rajamouli", description: "In ancient India, an adventurer becomes involved in a feud.", posterUrl: "https://m.media-amazon.com/images/S/pv-target-images/274431b8945f779acab499a1625c2a3c9ebe1054d112aed3e55cd89c7d2ce41c.jpg" },
    { id: 33, title: "Baahubali 2: The Conclusion", genre: "Action,Drama,Fantasy", language: "Telugu", year: 2017, rating: 8.2, director: "S.S. Rajamouli", description: "After learning about his heritage, Shiva questions his past.", posterUrl: "https://tse2.mm.bing.net/th/id/OIP.e0WLWqCIQSrRQvoRwnLpJwHaK-?pid=Api&P=0&h=180" },
    { id: 34, title: "Pushpa: The Rise", genre: "Action,Drama,Thriller", language: "Telugu", year: 2021, rating: 7.6, director: "Sukumar", description: "A laborer rises to become powerful.", posterUrl: "https://image.tmdb.org/t/p/original/jFHbrNh6LMnKKSz7nlflFyrwK5T.jpg" },
    { id: 35, title: "Arjun Reddy", genre: "Drama,Romance", language: "Telugu", year: 2017, rating: 8.2, director: "Sandeep Reddy Vanga", description: "A short-tempered medical student goes into a downward spiral.", posterUrl: "https://static.digit.in/OTT/v2/images/arjun-reddy-102268jpg" },
    { id: 36, title: "Eega", genre: "Comedy,Fantasy,SciFi", language: "Telugu", year: 2012, rating: 7.8, director: "S.S. Rajamouli", description: "A man is reincarnated as a housefly.", posterUrl: "https://m.media-amazon.com/images/M/MV5BMTA0MDFmMDMtMTE5OC00YWQ0LWIwZTUtOWIwMjk4Yjc3NGY1XkEyXkFqcGc@._V1_.jpg" },
    { id: 46, title: "KGF: Chapter 1", genre: "Action,Drama,Thriller", language: "Kannada", year: 2018, rating: 8.2, director: "Prashanth Neel", description: "In the 1970s, a gangster named Rocky emerges.", posterUrl: "https://m.media-amazon.com/images/M/MV5BM2M0YmIxNzItOWI4My00MmQzLWE0NGYtZTM3NjllNjIwZjc5XkEyXkFqcGc@._V1_FMjpg_UX1000_.jpg" },
    { id: 47, title: "KGF: Chapter 2", genre: "Action,Drama,Thriller", language: "Kannada", year: 2022, rating: 8.4, director: "Prashanth Neel", description: "The sequel continues the story of Rocky.", posterUrl: "https://image.tmdb.org/t/p/original/khNVygolU0TxLIDWff5tQlAhZ23.jpg" },
    { id: 48, title: "Kantara", genre: "Action,Adventure,Thriller", language: "Kannada", year: 2022, rating: 8.3, director: "Rishab Shetty", description: "A folk tale intertwined with a conflict.", posterUrl: "https://i.cdn.newsbytesapp.com/images/l76520231125105307.jpeg" },
    { id: 49, title: "Vikram", genre: "Action,Thriller,Crime", language: "Tamil", year: 2022, rating: 7.8, director: "Lokesh Kanagaraj", description: "A special investigator solves a murder case.", posterUrl: "https://tse1.mm.bing.net/th/id/OIP.uslFVMIIxR63n2lEMiACcwHaLH?pid=Api&P=0&h=180" },
    { id: 50, title: "Master", genre: "Action,Drama,Thriller", language: "Tamil", year: 2021, rating: 7.6, director: "Lokesh Kanagaraj", description: "A professor becomes the warden of a juvenile reform home.", posterUrl: "http://onlookersmedia.in/wp-content/uploads/2020/01/thalapathy-vijay-master-second-look-poster-2.jpg" },
    { id: 61, title: "Inception", genre: "SciFi,Action,Thriller", language: "English", year: 2010, rating: 8.8, director: "Christopher Nolan", description: "A thief who steals corporate secrets.", posterUrl: "https://c8.alamy.com/comp/2C4X05R/inception-2010-directed-by-christopher-nolan-and-starring-leonardo-dicaprio-joseph-gordon-levitt-ellen-page-tom-hardy-and-ken-watanabe-a-team-break-in-to-the-subconscious-of-a-businessman-using-dream-sharing-technology-in-order-a-plant-a-seed-to-influence-his-decision-in-the-real-world-2C4X05R.jpg" },
    { id: 62, title: "Interstellar", genre: "SciFi,Drama,Adventure", language: "English", year: 2014, rating: 8.6, director: "Christopher Nolan", description: "A team of explorers travel through a wormhole.", posterUrl: "https://mir-s3-cdn-cf.behance.net/project_modules/hd/297acd129204217.616629e21fe76.png" },
    { id: 63, title: "The Dark Knight", genre: "Action,Crime,Drama", language: "English", year: 2008, rating: 9.0, director: "Christopher Nolan", description: "When the Joker wreaks havoc on Gotham.", posterUrl: "https://www.prime1studio.com/on/demandware.static/-/Sites-p1s-master-catalog/default/dw99e309c9/images/HDMMDC-02/catalog/hdmmdc-02_a19.jpg" },
    { id: 64, title: "Avatar", genre: "Action,SciFi,Fantasy", language: "English", year: 2009, rating: 7.9, director: "James Cameron", description: "A paraplegic Marine dispatched to Pandora.", posterUrl: "https://wallpaperaccess.com/full/1076850.jpg" },
    { id: 65, title: "Avengers: Endgame", genre: "Action,SciFi,Adventure", language: "English", year: 2019, rating: 8.4, director: "Anthony Russo", description: "The Avengers assemble once more.", posterUrl: "https://m.media-amazon.com/images/S/pv-target-images/ae8093e4439b66320d3cc1f1fb96fa414530202ee4b21cc00a08d6b66de541d6.jpg" },
    { id: 81, title: "M.S. Dhoni: The Untold Story", genre: "Drama,Sports,Biography", language: "Hindi", year: 2016, rating: 7.8, director: "Neeraj Pandey", description: "The untold story of Mahendra Singh Dhoni.", posterUrl: "https://moviekoop.com/Images/Cover_Photos/MS-Dhoni-The-Untold-Story-Poster.jpg" },
    { id: 82, title: "Queen", genre: "Adventure,Comedy,Drama", language: "Hindi", year: 2014, rating: 8.2, director: "Vikas Bahl", description: "A girl goes on her honeymoon alone.", posterUrl: "https://assets.thehansindia.com/h-upload/2021/03/07/1035747-queen.webp" },
    { id: 99, title: "Jawan", genre: "Action,Thriller", language: "Hindi", year: 2023, rating: 7.5, director: "Atlee", description: "A man embarks on a mission to save the world.", posterUrl: "https://newsd.in/wp-content/uploads/2023/09/Jawan-Advance-Booking.jpg" },
    { id: 100, title: "Pathaan", genre: "Action,Thriller", language: "Hindi", year: 2023, rating: 7.8, director: "Siddharth Anand", description: "An Indian spy goes on a mission.", posterUrl: "https://i.ytimg.com/vi/Q26X8Gjk9Ns/maxresdefault.jpg" }
];

function generatePoster(title) {
    const colors = ['1a1a2e', '16213e', '0f3460', '1f4068', '2c3e50', '4a0e0e', '1b262c'];
    const color = colors[Math.abs(title.charCodeAt(0)) % colors.length];
    return "https://placehold.co/300x450/" + color + "/e50914?text=" + encodeURIComponent(title.substring(0, 10));
}

function getPosterUrl(movie) {
    if (movie.posterUrl && movie.posterUrl.length > 20 && movie.posterUrl.startsWith('http')) {
        return movie.posterUrl;
    }
    return generatePoster(movie.title);
}

function fetchMovies() {
    ALL_MOVIES = FALLBACK_MOVIES;
    console.log("Movies loaded:", ALL_MOVIES.length);
    
    const resultsSection = document.getElementById('resultsSection');
    const resultsContainer = document.getElementById('results');
    const resultsCount = document.getElementById('resultsCount');
    
    if (resultsSection && resultsContainer) {
        resultsSection.style.display = 'block';
        resultsCount.innerText = '(' + ALL_MOVIES.length + ' movies found)';
        resultsContainer.innerHTML = ALL_MOVIES.map(createMovieCard).join('');
    }
    
    updateMyListBadge();
}

function createMovieCard(movie) {
    const poster = getPosterUrl(movie);
    return '<div class="movie-card" onclick="openMovie(' + movie.id + ')"><img src="' + poster + '" class="poster" onerror="this.src=\'' + generatePoster(movie.title) + '\'" alt="' + movie.title + '"/><div class="movie-overlay"><div class="movie-title">' + movie.title + '</div><div class="movie-meta"><span>' + (movie.year || "") + '</span><span class="rating">★ ' + (movie.rating || "") + '</span></div></div></div>';
}

function openMovie(id) {
    const movie = ALL_MOVIES.find(m => m.id === id);
    if (!movie) return;
    
    currentMovie = movie;
    
    const poster = getPosterUrl(movie);
    document.getElementById("modalPoster").src = poster;
    document.getElementById("modalPoster").onerror = function() {
        this.src = generatePoster(movie.title);
    };
    document.getElementById("modalTitle").innerText = movie.title;
    document.getElementById("modalYear").innerText = movie.year || "";
    document.getElementById("modalRating").innerHTML = "★ " + (movie.rating || "");
    document.getElementById("modalDescription").innerText = movie.description || "No description available.";
    document.getElementById("modalGenre").innerText = movie.genre || "";
    document.getElementById("modalLanguage").innerText = movie.language || "";
    document.getElementById("modalDirector").innerText = movie.director || "";
    
    showRelatedMovies(movie);
    updateAddToListButton();
    
    document.getElementById("movieModal").style.display = "block";
}

function showRelatedMovies(movie) {
    const aiSimilar = document.getElementById('aiSimilar');
    if (!aiSimilar) return;
    
    const relatedMovies = ALL_MOVIES.filter(m => {
        if (m.id === movie.id) return false;
        const movieGenres = (movie.genre || "").toLowerCase().split(',');
        const mGenres = (m.genre || "").toLowerCase().split(',');
        const genreMatch = movieGenres.some(g => mGenres.includes(g.trim()));
        const langMatch = (m.language || "").toLowerCase() === (movie.language || "").toLowerCase();
        return genreMatch || langMatch;
    });
    
    const similarMovies = relatedMovies.slice(0, 5);
    
    if (similarMovies.length === 0) {
        aiSimilar.innerHTML = '<p style="color: #888;">No related movies found</p>';
        return;
    }
    
    aiSimilar.innerHTML = similarMovies.map(m => {
        const poster = getPosterUrl(m);
        return '<div class="ai-similar-movie" onclick="openMovie(' + m.id + ')"><img src="' + poster + '" onerror="this.src=\'' + generatePoster(m.title) + '\'" alt="' + m.title + '"/><p>' + m.title + '</p></div>';
    }).join('');
}

function closeModal() {
    document.getElementById("movieModal").style.display = "none";
}

function playMovie() {
    alert("Playing: " + (currentMovie ? currentMovie.title : "Movie"));
}

// ============================================================
// MY LIST FUNCTIONS
// ============================================================

function getMyListKey() {
    const user = localStorage.getItem("user") || "guest";
    return "myList_" + user;
}

function addToList() {
    if (!currentMovie) {
        showNotification("No movie selected", "error");
        return;
    }
    
    const user = localStorage.getItem("user");
    if (!user) {
        showNotification("Please sign in to add movies to your list", "error");
        return;
    }
    
    const myListKey = getMyListKey();
    let myList = JSON.parse(localStorage.getItem(myListKey) || "[]");
    
    const existingIndex = myList.findIndex(m => m.id === currentMovie.id);
    
    if (existingIndex > -1) {
        showNotification("Movie already in your list!", "info");
        return;
    }
    
    myList.push(currentMovie);
    localStorage.setItem(myListKey, JSON.stringify(myList));
    
    showNotification("Added \"" + currentMovie.title + "\" to My List!", "success");
    updateAddToListButton();
    updateMyListBadge();
}

function removeFromList(movieId) {
    const myListKey = getMyListKey();
    let myList = JSON.parse(localStorage.getItem(myListKey) || "[]");
    myList = myList.filter(m => m.id !== movieId);
    localStorage.setItem(myListKey, JSON.stringify(myList));
    displayMyList();
    updateMyListBadge();
    showNotification("Movie removed from your list", "success");
}

function getMyList() {
    const myListKey = getMyListKey();
    return JSON.parse(localStorage.getItem(myListKey) || "[]");
}

function isInMyList(movieId) {
    const myList = getMyList();
    return myList.some(m => m.id === movieId);
}

function updateAddToListButton() {
    const btn = document.getElementById('addToListBtn');
    if (!btn) return;
    
    if (currentMovie && isInMyList(currentMovie.id)) {
        btn.innerHTML = '<i class="fas fa-check"></i> In My List';
        btn.classList.add('in-list');
    } else {
        btn.innerHTML = '<i class="fas fa-plus"></i> My List';
        btn.classList.remove('in-list');
    }
}

function updateMyListBadge() {
    const badge = document.getElementById('myListBadge');
    if (!badge) return;
    
    const myList = getMyList();
    const count = myList.length;
    
    if (count > 0) {
        badge.style.display = 'inline-block';
        badge.innerText = count;
    } else {
        badge.style.display = 'none';
    }
}

function displayMyList() {
    const myList = getMyList();
    const myListSection = document.getElementById("myListSection");
    const myListContainer = document.getElementById("myList");
    const myListCount = document.getElementById("myListCount");
    const myListNotice = document.getElementById("myListNotice");
    
    if (!myListSection) return;
    
    if (myList.length === 0) {
        myListSection.style.display = "block";
        if (myListNotice) myListNotice.style.display = "flex";
        myListContainer.innerHTML = '';
        myListCount.innerText = "(0 movies)";
        return;
    }
    
    if (myListNotice) myListNotice.style.display = "none";
    myListSection.style.display = "block";
    myListCount.innerText = "(" + myList.length + " movies)";
    
    myListContainer.innerHTML = myList.map(movie => {
        const poster = getPosterUrl(movie);
        return '<div class="movie-card my-list-card" onclick="openMovie(' + movie.id + ')"><img src="' + poster + '" class="poster" onerror="this.src=\'' + generatePoster(movie.title) + '\'" alt="' + movie.title + '"/><div class="movie-overlay"><div class="movie-title">' + movie.title + '</div><div class="movie-meta"><span>' + (movie.year || "") + '</span><span class="rating">★ ' + (movie.rating || "") + '</span></div><div class="my-list-actions"><button class="watch-btn" onclick="event.stopPropagation(); openMovie(' + movie.id + ')"><i class="fas fa-play"></i></button><button class="remove-btn" onclick="event.stopPropagation(); removeFromList(' + movie.id + ')"><i class="fas fa-trash"></i></button></div></div></div>';
    }).join('');
}

function showNotification(message, type) {
    const existing = document.querySelector('.notification');
    if (existing) existing.remove();
    
    const notification = document.createElement('div');
    notification.className = 'notification ' + type;
    
    const iconClass = type === 'success' ? 'check-circle' : type === 'error' ? 'exclamation-circle' : 'info-circle';
    notification.innerHTML = '<i class="fas fa-' + iconClass + '"></i><span>' + message + '</span>';
    
    const bgColor = type === 'success' ? '#28a745' : type === 'error' ? '#dc3545' : '#17a2b8';
    notification.style.cssText = 'position: fixed; top: 80px; right: 20px; padding: 15px 25px; border-radius: 8px; color: white; font-weight: 500; z-index: 3000; animation: slideIn 0.3s ease; background: ' + bgColor + '; box-shadow: 0 4px 15px rgba(0,0,0,0.3);';
    
    document.body.appendChild(notification);
    
    setTimeout(() => {
        notification.style.animation = 'slideOut 0.3s ease';
        setTimeout(() => notification.remove(), 300);
    }, 3000);
}

function showMyList() {
    document.getElementById("resultsSection").style.display = "none";
    document.querySelector(".hero").style.display = "none";
    displayMyList();
    
    const navLinks = document.querySelectorAll('.nav-link');
    navLinks.forEach(link => link.classList.remove('active'));
    const myListLink = document.getElementById('myListLink');
    if (myListLink) myListLink.classList.add('active');
}

function showHome() {
    document.querySelector(".hero").style.display = "flex";
    document.getElementById("resultsSection").style.display = "block";
    const myListSection = document.getElementById("myListSection");
    if (myListSection) myListSection.style.display = "none";
    
    const navLinks = document.querySelectorAll('.nav-link');
    navLinks.forEach(link => link.classList.remove('active'));
}

function logout() {
    localStorage.removeItem("user");
    updateUI();
}

function updateUI() {
    const user = localStorage.getItem("user");
    if (user) {
        document.getElementById("loginPrompt").style.display = "none";
        document.getElementById("userInfo").style.display = "flex";
        document.getElementById("userEmail").innerText = user;
    } else {
        document.getElementById("loginPrompt").style.display = "block";
        document.getElementById("userInfo").style.display = "none";
    }
    updateMyListBadge();
}

window.onload = function() {
    updateUI();
    fetchMovies();
};

window.onclick = function(event) {
    const modal = document.getElementById("movieModal");
    if (event.target === modal) {
        closeModal();
    }
};
