package com.example.gamesuggester.model

enum class Genre(val title: String, val bgUrl: String) {
    Action(
        "Action",
        "https://th.bing.com/th/id/R.6ecb7726bbb98df7cb67b5c106cb258e?rik=uhPqtCHRmrQigA&riu=http%3a%2f%2f2.bp.blogspot.com%2f-Vt8iVIfuiC8%2fUEMJHh2OgBI%2fAAAAAAAAISs%2f8CSOG2mLjac%2fs0%2fbattlefield-3-action-game-1920x1080-wallpaper.jpg&ehk=ng7hpeJSdBZMnQnRF%2fekrRcLkr%2bsgnbzjA%2bRyuO%2b47E%3d&risl=&pid=ImgRaw&r=0"
    ),
    ActionAdventure(
        "Action-adventure",
        "https://wallpaperbat.com/img/9715716-desktop-background-wallpaper-for-4k-uhd.jpg"
    ),
    Adventure(
        "Adventure",
        "https://wallpaperaccess.com/full/3514815.jpg"
    ),
    Puzzle(
        "Puzzle",
        "https://wallpapercat.com/w/full/8/f/f/1512589-1920x1080-desktop-1080p-puzzle-game-background.jpg"
    ),
    RolePlaying(
        "Role-playing",
        "https://cdn1.epicgames.com/offer/14ee004dadc142faaaece5a6270fb628/EGS_TheWitcher3WildHuntCompleteEdition_CDPROJEKTRED_S1_2560x1440-82eb5cf8f725e329d3194920c0c0b64f"
    ),
    Simulation(
        "Simulation",
        "https://tse2.mm.bing.net/th/id/OIP.U1NlBs6iIxUYlcI37RqwDAHaEK?rs=1&pid=ImgDetMain&o=7&rm=3"
    ),
    Strategy(
        "Strategy",
        "https://wallpaperbat.com/img/9715713-dark-fantasy-action-game-hd-wallpaper.jpg"
    ),
    Sports(
        "Sports",
        "https://images8.alphacoders.com/125/1257786.jpg"
    );
}

data class Game(
    val id: String,
    val title: String,
    val genre: Genre,
    val about: String,
    val posterUrl: String,
    val youtubeUrl: String,
    val rating: Double,
    val screenshots: List<String> = emptyList()
)
