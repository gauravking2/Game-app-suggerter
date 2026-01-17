package com.example.gamesuggester.data

import com.example.gamesuggester.model.Game
import com.example.gamesuggester.model.Genre

object FakeRepo {
    private val all = listOf(
        Game("doom_eternal","DOOM Eternal", Genre.Action, "Fast-paced demon-slaying shooter with aggressive movement.", "https://wallpaperaccess.com/full/2631923.png", "https://www.youtube.com/results?search_query=DOOM+Eternal+gameplay", 4.3),
        Game("sekiro","Sekiro: Shadows Die Twice", Genre.Action, "Precision swordplay focused on posture and parries.", "https://tse1.mm.bing.net/th/id/OIP.ZE6jYczul2fccLL4o8GlJAHaEo?cb=ucfimgc2&rs=1&pid=ImgDetMain&o=7&rm=3", "https://www.youtube.com/results?search_query=Sekiro+Shadows+Die+Twice+gameplay", 3.9),
        Game("hades","Hades", Genre.Action, "Roguelike action with deep builds and reactive narrative.", "https://as1.ftcdn.net/v2/jpg/05/70/50/24/1000_F_570502442_jquAIzwG8Lp0DVCGz3k0NEOJBkJvWgZO.jpg", "https://www.youtube.com/results?search_query=Hades+gameplay", 4.6),
        Game("nier_automata","NieR: Automata", Genre.Action, "Stylish combat meets existential sci‑fi story.", "https://th.bing.com/th/id/OIP.q9hNwJ5G5gbWNqws9sB1_wHaEK?o=7&cb=ucfimgc2rm=3&rs=1&pid=ImgDetMain&o=7&rm=3", "https://www.youtube.com/results?search_query=NieR+Automata+gameplay", 4.3),
        Game("bayonetta","Bayonetta", Genre.Action, "Over‑the‑top combos and witch time dodges.", "https://tse3.mm.bing.net/th/id/OIP.BUIUp8nVKUx5mxVQUcQJYQHaEo?cb=ucfimgc2&rs=1&pid=ImgDetMain&o=7&rm=3", "https://www.youtube.com/results?search_query=Bayonetta+gameplay", 4.2),
        Game("dmc5","Devil May Cry 5", Genre.Action, "High‑speed demon hunting with multiple styles.", "https://th.bing.com/th/id/OIP.UHV8etEIddKUTYn96lG-ggHaHa?o=7&cb=ucfimgc2rm=3&rs=1&pid=ImgDetMain&o=7&rm=3", "https://www.youtube.com/results?search_query=Devil+May+Cry+5+gameplay", 4.6),
        Game("katana_zero","Katana ZERO", Genre.Action, "Neon action with time‑slowing and one‑hit kills.", "https://tse1.mm.bing.net/th/id/OIP.Sm-hJrpcfitsnn7-KtOpjgHaEK?cb=ucfimgc2&rs=1&pid=ImgDetMain&o=7&rm=3", "https://www.youtube.com/results?search_query=Katana+ZERO+gameplay", 4.4),
        Game("cuphead","Cuphead", Genre.Action, "Boss‑rush run‑and‑gun with 1930s cartoon flair.", "https://tse1.mm.bing.net/th/id/OIP.fPQxIaNn2k9WWb753SCk7QHaEK?cb=ucfimgc2&rs=1&pid=ImgDetMain&o=7&rm=3", "https://www.youtube.com/results?search_query=Cuphead+gameplay", 4.6),
        Game("hotline_miami","Hotline Miami", Genre.Action, "Ultra‑fast top‑down action and brutal tactics.", "https://tse2.mm.bing.net/th/id/OIP.eZjlgDKsye_-x92_0FAdDgHaEK?cb=ucfimgc2&rs=1&pid=ImgDetMain&o=7&rm=3", "https://www.youtube.com/results?search_query=Hotline+Miami+gameplay", 4.7),
        Game("ghostrunner","Ghostrunner", Genre.Action, "Parkour and one‑hit katana strikes in cyberpunk towers.", "https://cdn1.epicgames.com/offer/708f57aaa04b42ef885be16c8288f0ac/EGS_Ghostrunner2_OneMoreLevel_S2_1200x1600-12ae7597b946ad94ac75680eb735be07", "https://www.youtube.com/results?search_query=Ghostrunner+gameplay", 3.8),
        Game("returnal","Returnal", Genre.Action, "Bullet‑hell roguelike shooter with time loops.", "https://tse1.mm.bing.net/th/id/OIP.avboSp-ldO50L-qsCANFsgHaD4?cb=ucfimgc2&rs=1&pid=ImgDetMain&o=7&rm=3", "https://www.youtube.com/results?search_query=Returnal+gameplay", 4.7),
        Game("mad_max","Mad Max", Genre.Action, "Vehicular combat and scavenging in the wasteland.", "https://tse2.mm.bing.net/th/id/OIP.AebCcM1B2Di4paFJCdGdYQHaEK?cb=ucfimgc2&rs=1&pid=ImgDetMain&o=7&rm=3", "https://www.youtube.com/results?search_query=Mad+Max+gameplay", 4.8),
        Game("control","Control", Genre.Action, "Telekinetic gunplay inside a shifting paranormal building.", "https://tse1.mm.bing.net/th/id/OIP.IrwsX2lEJj7u5BR7WtoTywHaHa?cb=ucfimgc2&rs=1&pid=ImgDetMain&o=7&rm=3", "https://www.youtube.com/results?search_query=Control+gameplay", 4.6),
        // ✅ Action-Adventure games with working image URLs
        Game("elden_ring","Elden Ring", Genre.ActionAdventure,
            "Open-world action-adventure RPG with rich exploration.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/1245620/header.jpg",
            "https://www.youtube.com/results?search_query=Elden+Ring+gameplay", 3.9),

        Game("zelda_botw","The Legend of Zelda: Breath of the Wild", Genre.ActionAdventure,
            "Physics-driven sandbox exploration and puzzles.",
            "https://tse3.mm.bing.net/th/id/OIP.89c7t46UzIAqA5A5_EW4LwHaEK?cb=ucfimgc2&rs=1&pid=ImgDetMain&o=7&rm=3",
            "https://www.youtube.com/results?search_query=The+Legend+of+Zelda+Breath+of+the+Wild+gameplay", 4.5),

        Game("tombraider","Rise of the Tomb Raider", Genre.ActionAdventure,
            "Lara explores Siberia with traversal and discovery.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/391220/header.jpg",
            "https://www.youtube.com/results?search_query=Rise+of+the+Tomb+Raider+gameplay", 4.0),

        Game("uncharted4","Uncharted 4: A Thief's End", Genre.ActionAdventure,
            "Cinematic treasure-hunting with big set-pieces.",
            "https://assets2.ignimgs.com/2015/06/03/uncharted-4-button-v2jpg-5a448e.jpg",
            "https://www.youtube.com/results?search_query=Uncharted+4+A+Thief+s+End+gameplay", 4.9),

        Game("ghost_of_tsushima","Ghost of Tsushima", Genre.ActionAdventure,
            "Open-world samurai adventure with duels and stealth.",
            "https://wallpapers.com/images/hd/ghost-of-tsushima-jin-sakai-approaching-enemies-4k-1xhzjfiys7udfsqm.jpg",
            "https://www.youtube.com/results?search_query=Ghost+of+Tsushima+gameplay", 4.2),

        Game("horizon_zero_dawn","Horizon Zero Dawn", Genre.ActionAdventure,
            "Hunt robotic beasts in a post-apocalyptic world.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/1151640/header.jpg",
            "https://www.youtube.com/results?search_query=Horizon+Zero+Dawn+gameplay", 4.8),

        Game("spider_man_ps4","Marvel's Spider-Man", Genre.ActionAdventure,
            "Swing through NYC with fluid combat and story.",
            "https://th.bing.com/th/id/OIP.SzrMHdMqFKgJrN71rspeUwHaFj?o=7&cb=ucfimgc2rm=3&rs=1&pid=ImgDetMain&o=7&rm=3",
            "https://www.youtube.com/results?search_query=Marvel+s+Spider+Man+gameplay", 4.7),

        Game("assassins_creed_odyssey","Assassin's Creed Odyssey", Genre.ActionAdventure,
            "Ancient Greece odyssey with naval battles and quests.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/812140/header.jpg",
            "https://www.youtube.com/results?search_query=Assassin+s+Creed+Odyssey+gameplay", 4.8),

        Game("star_wars_jfo","Star Wars Jedi: Fallen Order", Genre.ActionAdventure,
            "Souls-lite lightsaber combat and exploration.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/1172380/header.jpg",
            "https://www.youtube.com/results?search_query=Star+Wars+Jedi+Fallen+Order+gameplay", 4.1),

        Game("batman_arkham_city","Batman: Arkham City", Genre.ActionAdventure,
            "Predator stealth and free-flow combat as the Dark Knight.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/200260/header.jpg",
            "https://www.youtube.com/results?search_query=Batman+Arkham+City+gameplay", 3.9),

        Game("alan_wake_2","Alan Wake II", Genre.ActionAdventure,
            "Survival horror with meta storytelling and investigation.",
            "https://tse3.mm.bing.net/th/id/OIP.rU04Uw9P4TZdh51vmHIGlgHaHa?cb=ucfimgc2&w=1024&h=1024&rs=1&pid=ImgDetMain&o=7&rm=3",
            "https://www.youtube.com/results?search_query=Alan+Wake+II+gameplay", 4.2),

        Game("god_of_war_2018","God of War (2018)", Genre.ActionAdventure,
            "A father-son journey with weighty axe combat.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/1593500/header.jpg",
            "https://www.youtube.com/results?search_query=God+of+War+2018+gameplay", 4.8),

        Game("days_gone","Days Gone", Genre.ActionAdventure,
            "Open-world survival with hordes of Freakers.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/1259420/header.jpg",
            "https://www.youtube.com/results?search_query=Days+Gone+gameplay", 4.2),


        // ✅ Adventure games with verified working image URLs
        Game("life_is_strange","Life Is Strange", Genre.Adventure,
            "Choice-driven story with time-rewind mechanic.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/319630/header.jpg",
            "https://www.youtube.com/results?search_query=Life+Is+Strange+gameplay", 4.8),

        Game("firewatch","Firewatch", Genre.Adventure,
            "First-person mystery in the Wyoming wilderness.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/383870/header.jpg",
            "https://www.youtube.com/results?search_query=Firewatch+gameplay", 4.4),

        Game("oxenfree","Oxenfree", Genre.Adventure,
            "Supernatural thriller with natural dialogue system.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/388880/header.jpg",
            "https://www.youtube.com/results?search_query=Oxenfree+gameplay", 3.9),

        Game("kentucky_route_zero","Kentucky Route Zero", Genre.Adventure,
            "Surreal road-trip through magic realism.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/231200/header.jpg",
            "https://www.youtube.com/results?search_query=Kentucky+Route+Zero+gameplay", 3.8),

        Game("disco_elysium","Disco Elysium", Genre.Adventure,
            "Dialogue-heavy detective RPG with deep skill checks.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/632470/header.jpg",
            "https://www.youtube.com/results?search_query=Disco+Elysium+gameplay", 4.5),

        Game("soma","SOMA", Genre.Adventure,
            "Sci-fi horror questioning identity and consciousness.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/282140/header.jpg",
            "https://www.youtube.com/results?search_query=SOMA+gameplay", 4.1),

        Game("what_remains_of_edith_finch","What Remains of Edith Finch", Genre.Adventure,
            "Vignettes exploring a family’s strange fates.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/501300/header.jpg",
            "https://www.youtube.com/results?search_query=What+Remains+of+Edith+Finch+gameplay", 4.6),

        Game("telltale_walking_dead","The Walking Dead (Telltale)", Genre.Adventure,
            "Emotional, choice-driven survival narrative.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/207610/header.jpg",
            "https://www.youtube.com/results?search_query=The+Walking+Dead+Telltale+gameplay", 4.7),

        Game("her_story","Her Story", Genre.Adventure,
            "Non-linear FMV investigation via video archive search.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/368370/header.jpg",
            "https://www.youtube.com/results?search_query=Her+Story+gameplay", 4.3),

        Game("grim_fandango","Grim Fandango Remastered", Genre.Adventure,
            "Noir comedy in the Land of the Dead.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/316790/header.jpg",
            "https://www.youtube.com/results?search_query=Grim+Fandango+Remastered+gameplay", 4.5),

        Game("samorost3","Samorost 3", Genre.Adventure,
            "Whimsical exploration and puzzles in alien worlds.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/421120/header.jpg",
            "https://www.youtube.com/results?search_query=Samorost+3+gameplay", 4.3),

        Game("monkey_island_se","The Secret of Monkey Island: Special Edition", Genre.Adventure,
            "Classic pirate comedy point-and-click.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/32360/header.jpg",
            "https://www.youtube.com/results?search_query=The+Secret+of+Monkey+Island+Special+Edition+gameplay", 4.6),

        // ✅ Puzzle games with verified working image URLs
        Game("portal2","Portal 2", Genre.Puzzle,
            "Ingenious first-person physics puzzles with portals.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/620/header.jpg",
            "https://www.youtube.com/results?search_query=Portal+2+gameplay", 4.1),

        Game("the_witness","The Witness", Genre.Puzzle,
            "Open-world line puzzles unlocking layered rules.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/210970/header.jpg",
            "https://www.youtube.com/results?search_query=The+Witness+gameplay", 3.9),

        Game("baba_is_you","Baba Is You", Genre.Puzzle,
            "Rule-bending word blocks that rewrite the game.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/736260/header.jpg",
            "https://www.youtube.com/results?search_query=Baba+Is+You+gameplay", 3.8),

        Game("inside","INSIDE", Genre.Puzzle,
            "Atmospheric puzzle-platformer with striking visuals.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/304430/header.jpg",
            "https://www.youtube.com/results?search_query=INSIDE+gameplay", 4.5),

        Game("limbo","Limbo", Genre.Puzzle,
            "Monochrome side-scrolling puzzles and peril.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/48000/header.jpg",
            "https://www.youtube.com/results?search_query=Limbo+gameplay", 4.2),

        Game("tetris_effect","Tetris Effect", Genre.Puzzle,
            "Synesthetic Tetris experience with music and particles.",
            "https://tse2.mm.bing.net/th/id/OIP.hP6o3ofJj4oeftUjS8IHYQHaEK?cb=ucfimgc2&rs=1&pid=ImgDetMain&o=7&rm=3",
            "https://www.youtube.com/results?search_query=Tetris+Effect+gameplay", 4.5),

        Game("human_fall_flat","Human: Fall Flat", Genre.Puzzle,
            "Goofy physics puzzles with wobbly characters.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/477160/header.jpg",
            "https://www.youtube.com/results?search_query=Human+Fall+Flat+gameplay", 4.4),

        Game("untitled_goose_game","Untitled Goose Game", Genre.Puzzle,
            "Silly stealth puzzles as a horrible goose.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/837470/header.jpg",
            "https://www.youtube.com/results?search_query=Untitled+Goose+Game+gameplay", 4.0),

        Game("the_talos_principle","The Talos Principle", Genre.Puzzle,
            "Philosophical first-person logic puzzles.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/257510/header.jpg",
            "https://www.youtube.com/results?search_query=The+Talos+Principle+gameplay", 4.5),

        Game("superliminal","Superliminal", Genre.Puzzle,
            "Forced-perspective puzzles that play with scale.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/1049410/header.jpg",
            "https://www.youtube.com/results?search_query=Superliminal+gameplay", 4.5),

        Game("gorogoa","Gorogoa", Genre.Puzzle,
            "Hand-drawn, panel-shifting visual puzzles.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/557600/header.jpg",
            "https://www.youtube.com/results?search_query=Gorogoa+gameplay", 4.1),

        Game("the_room_three","The Room Three", Genre.Puzzle,
            "Intricate tactile puzzle boxes and secrets.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/456750/header.jpg",
            "https://www.youtube.com/results?search_query=The+Room+Three+gameplay", 4.1),

        // ✅ Role-Playing (RPG) games with verified working image URLs
        Game("witcher3","The Witcher 3: Wild Hunt", Genre.RolePlaying,
            "Story-rich open-world RPG as Geralt the monster slayer.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/292030/header.jpg",
            "https://www.youtube.com/results?search_query=The+Witcher+3+Wild+Hunt+gameplay", 4.4),

        Game("skyrim","The Elder Scrolls V: Skyrim", Genre.RolePlaying,
            "Epic open-world fantasy with endless builds.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/72850/header.jpg",
            "https://www.youtube.com/results?search_query=The+Elder+Scrolls+V+Skyrim+gameplay", 4.4),

        Game("baldurs_gate_3","Baldur’s Gate 3", Genre.RolePlaying,
            "Party-based CRPG with deep choices and systems.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/1086940/header.jpg",
            "https://www.youtube.com/results?search_query=Baldur+s+Gate+3+gameplay", 4.1),

        Game("persona5_royal","Persona 5 Royal", Genre.RolePlaying,
            "Stylish JRPG about phantom thieves and social links.",
            "https://tse1.mm.bing.net/th/id/OIP.LoFgwJtcI3RtoiNtPCiSVwHaHa?cb=ucfimgc2&rs=1&pid=ImgDetMain&o=7&rm=3",
            "https://www.youtube.com/results?search_query=Persona+5+Royal+gameplay", 4.8),

        Game("mass_effect_2","Mass Effect 2", Genre.RolePlaying,
            "Cinematic squad RPG with impactful choices.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/24980/header.jpg",
            "https://www.youtube.com/results?search_query=Mass+Effect+2+gameplay", 4.7),

        Game("divinity_os2","Divinity: Original Sin 2", Genre.RolePlaying,
            "Tactical CRPG with systemic combat and co-op.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/435150/header.jpg",
            "https://www.youtube.com/results?search_query=Divinity+Original+Sin+2+gameplay", 4.4),

        Game("dragon_age_origins","Dragon Age: Origins", Genre.RolePlaying,
            "Origins-driven dark fantasy with party tactics.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/17450/header.jpg",
            "https://www.youtube.com/results?search_query=Dragon+Age+Origins+gameplay", 4.9),

        Game("elden_ring_rpg","Elden Ring", Genre.RolePlaying,
            "Soulsborne RPG freedom with vast exploration.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/1245620/header.jpg",
            "https://www.youtube.com/results?search_query=Elden+Ring+gameplay", 4.3),

        Game("fallout_new_vegas","Fallout: New Vegas", Genre.RolePlaying,
            "Choice-rich wasteland RPG with factions.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/22380/header.jpg",
            "https://www.youtube.com/results?search_query=Fallout+New+Vegas+gameplay", 4.0),

        Game("starfield","Starfield", Genre.RolePlaying,
            "Spacefaring RPG with ship building and exploration.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/1716740/header.jpg",
            "https://www.youtube.com/results?search_query=Starfield+gameplay", 4.4),

        Game("bloodborne","Bloodborne", Genre.RolePlaying,
            "Gothic action-RPG with aggressive combat.",
            "https://image.api.playstation.com/cdn/UP9000/CUSA00900_00/b5uuNMulpxnRpWZDG7lPexwMY7i9Pns7.png",
            "https://www.youtube.com/results?search_query=Bloodborne+gameplay", 4.5),

        Game("monster_hunter_world","Monster Hunter: World", Genre.RolePlaying,
            "Hunt massive beasts and craft powerful gear.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/582010/header.jpg",
            "https://www.youtube.com/results?search_query=Monster+Hunter+World+gameplay", 4.8),

        // ✅ Simulation games with verified working image URLs
        Game("cities_skylines","Cities: Skylines", Genre.Simulation,
            "Deep city-building with traffic and zoning.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/255710/header.jpg",
            "https://www.youtube.com/results?search_query=Cities+Skylines+gameplay", 4.5),

        Game("stardew_valley","Stardew Valley", Genre.Simulation,
            "Farming, relationships, and cozy exploration.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/413150/header.jpg",
            "https://www.youtube.com/results?search_query=Stardew+Valley+gameplay", 4.8),

        Game("the_sims_4","The Sims 4", Genre.Simulation,
            "Life sim with building, careers, and drama.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/1222670/header.jpg",
            "https://www.youtube.com/results?search_query=The+Sims+4+gameplay", 4.6),

        Game("ms_flight_sim_2020","Microsoft Flight Simulator (2020)", Genre.Simulation,
            "Hyper-realistic global flight simulation.",
            "https://store-images.s-microsoft.com/image/apps.1351.14377492558798445.319163e9-0c55-4be6-a4bb-aa431ab21aa6.9628d866-9893-4b50-948d-498b4cd57d5c",
            "https://www.youtube.com/results?search_query=Microsoft+Flight+Simulator+2020+gameplay", 4.7),

        Game("euro_truck_sim_2","Euro Truck Simulator 2", Genre.Simulation,
            "Long-haul trucking across Europe.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/227300/header.jpg",
            "https://www.youtube.com/results?search_query=Euro+Truck+Simulator+2+gameplay", 4.5),

        Game("powerwash_simulator","PowerWash Simulator", Genre.Simulation,
            "Oddly satisfying cleaning sim.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/1290000/header.jpg",
            "https://www.youtube.com/results?search_query=PowerWash+Simulator+gameplay", 4.0),

        Game("factorio","Factorio", Genre.Simulation,
            "Automation and factory-building optimization.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/427520/header.jpg",
            "https://www.youtube.com/results?search_query=Factorio+gameplay", 4.7),

        Game("rimworld","RimWorld", Genre.Simulation,
            "Colony sim with emergent AI-driven stories.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/294100/header.jpg",
            "https://www.youtube.com/results?search_query=RimWorld+gameplay", 4.1),

        Game("football_manager_2024","Football Manager 2024", Genre.Simulation,
            "Run a club with tactics, scouting, and transfers.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/1904540/header.jpg",
            "https://www.youtube.com/results?search_query=Football+Manager+2024+gameplay", 4.5),

        Game("farming_simulator_22","Farming Simulator 22", Genre.Simulation,
            "Modern agriculture with realistic machinery.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/1248130/header.jpg",
            "https://www.youtube.com/results?search_query=Farming+Simulator+22+gameplay", 4.8),

        Game("kerbal_space_program","Kerbal Space Program", Genre.Simulation,
            "Build rockets, learn orbital mechanics, explode.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/220200/header.jpg",
            "https://www.youtube.com/results?search_query=Kerbal+Space+Program+gameplay", 4.7),

        Game("house_flipper","House Flipper", Genre.Simulation,
            "Buy, renovate, and flip houses for profit.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/613100/header.jpg",
            "https://www.youtube.com/results?search_query=House+Flipper+gameplay", 4.0),

        // ✅ Strategy games with verified working image URLs
        Game("civilization_vi","Sid Meier’s Civilization VI", Genre.Strategy,
            "Turn-based 4X empire building across eras.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/289070/header.jpg",
            "https://www.youtube.com/results?search_query=Sid+Meier+s+Civilization+VI+gameplay", 4.0),

        Game("xcom2","XCOM 2", Genre.Strategy,
            "Tactical turn-based combat vs alien occupation.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/268500/header.jpg",
            "https://www.youtube.com/results?search_query=XCOM+2+gameplay", 4.4),

        Game("starcraft2","StarCraft II", Genre.Strategy,
            "Iconic RTS with three asymmetric races.",
            "https://upload.wikimedia.org/wikipedia/en/7/7e/StarCraft_II_-_Box_Art.jpg",
            "https://www.youtube.com/results?search_query=StarCraft+II+gameplay", 4.3),

        Game("age_of_empires_ii_de","Age of Empires II: Definitive Edition", Genre.Strategy,
            "Classic RTS remastered with huge content.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/813780/header.jpg",
            "https://www.youtube.com/results?search_query=Age+of+Empires+II+Definitive+Edition+gameplay", 4.4),

        Game("total_war_warhammer_3","Total War: Warhammer III", Genre.Strategy,
            "Grand strategy meets real-time battles.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/1142710/header.jpg",
            "https://www.youtube.com/results?search_query=Total+War+Warhammer+III+gameplay", 4.2),

        Game("crusader_kings_3","Crusader Kings III", Genre.Strategy,
            "Dynastic intrigue and emergent medieval drama.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/1158310/header.jpg",
            "https://www.youtube.com/results?search_query=Crusader+Kings+III+gameplay", 4.2),

        Game("company_of_heroes_2","Company of Heroes 2", Genre.Strategy,
            "WWII RTS with cover and suppression systems.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/231430/header.jpg",
            "https://www.youtube.com/results?search_query=Company+of+Heroes+2+gameplay", 3.8),

        Game("endless_legend","Endless Legend", Genre.Strategy,
            "Fantasy 4X with asymmetric factions.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/289130/header.jpg",
            "https://www.youtube.com/results?search_query=Endless+Legend+gameplay", 4.4),

        Game("anno_1800","Anno 1800", Genre.Strategy,
            "Industrial-age city-building and trade.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/916440/header.jpg",
            "https://www.youtube.com/results?search_query=Anno+1800+gameplay", 4.6),

        Game("into_the_breach","Into the Breach", Genre.Strategy,
            "Perfect-information tactics with time travel.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/590380/header.jpg",
            "https://www.youtube.com/results?search_query=Into+the+Breach+gameplay", 4.2),

        Game("oxygen_not_included","Oxygen Not Included", Genre.Strategy,
            "Colony sim managing gas, heat, and plumbing.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/457140/header.jpg",
            "https://www.youtube.com/results?search_query=Oxygen+Not+Included+gameplay", 4.6),

        Game("dota2","Dota 2", Genre.Strategy,
            "5v5 MOBA with deep hero synergies.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/570/header.jpg",
            "https://www.youtube.com/results?search_query=Dota+2+gameplay", 4.4),

        Game("league_of_legends","League of Legends", Genre.Strategy,
            "Fast-paced MOBA with massive roster.",
            "https://upload.wikimedia.org/wikipedia/en/7/77/League_of_Legends_logo.png",
            "https://www.youtube.com/results?search_query=League+of+Legends+gameplay", 3.9),

        // ✅ Sports games with verified working image URLs
        Game("fifa23","FIFA 23", Genre.Sports,
            "Football sim with licensed leagues and clubs.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/1811260/header.jpg",
            "https://www.youtube.com/results?search_query=FIFA+23+gameplay", 3.9),

        Game("nba2k24","NBA 2K24", Genre.Sports,
            "Basketball sim with MyCareer and online modes.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/2338770/header.jpg",
            "https://www.youtube.com/results?search_query=NBA+2K24+gameplay", 4.6),

        Game("forza_horizon5","Forza Horizon 5", Genre.Sports,
            "Open-world racing across Mexico.",
            "https://cdn1.epicgames.com/salesEvent/salesEvent/EGS_ForzaHorizon5_PlaygroundGames_S2_1200x1600-b58ec0a0702d3c4405b88b16a68b4b52",
            "https://www.youtube.com/results?search_query=Forza+Horizon+5+gameplay", 4.4),

        Game("gran_turismo7","Gran Turismo 7", Genre.Sports,
            "Realistic sim racing with stunning visuals.",
            "https://upload.wikimedia.org/wikipedia/en/d/d2/Gran_Turismo_7_cover_art.jpg",
            "https://www.youtube.com/results?search_query=Gran+Turismo+7+gameplay", 4.5),

        Game("rocket_league","Rocket League", Genre.Sports,
            "Cars playing rocket-powered football.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/252950/header.jpg",
            "https://www.youtube.com/results?search_query=Rocket+League+gameplay", 4.4),

        Game("tony_hawk_1_2","Tony Hawk’s Pro Skater 1+2", Genre.Sports,
            "Arcade skateboarding perfected.",
            "https://upload.wikimedia.org/wikipedia/en/f/fb/Tony_Hawk%27s_Pro_Skater_1_%2B_2_cover_art.jpg",
            "https://www.youtube.com/results?search_query=Tony+Hawk+s+Pro+Skater+1+2+gameplay", 4.0),

        Game("f1_23","F1 23", Genre.Sports,
            "Official Formula One racing sim.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/2108330/header.jpg",
            "https://www.youtube.com/results?search_query=F1+23+gameplay", 3.9),

        Game("nhl_24","NHL 24", Genre.Sports,
            "Ice hockey sim with modern features.",
            "https://image.api.playstation.com/vulcan/ap/rnd/202309/0709/9f45dcf9b2363eebdfc83a22cb5b4a82dcf0cb0edb4b982a.jpg",
            "https://www.youtube.com/results?search_query=NHL+24+gameplay", 4.9),

        Game("ea_fc_24","EA Sports FC 24", Genre.Sports,
            "Rebrand of FIFA with new systems.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/2195250/header.jpg",
            "https://www.youtube.com/results?search_query=EA+Sports+FC+24+gameplay", 4.5),

        Game("madden_24","Madden NFL 24", Genre.Sports,
            "American football franchise mode and MUT.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/2378980/header.jpg",
            "https://www.youtube.com/results?search_query=Madden+NFL+24+gameplay", 4.7),

        Game("mlb_the_show_23","MLB The Show 23", Genre.Sports,
            "Authentic baseball with deep modes.",
            "https://upload.wikimedia.org/wikipedia/en/a/a3/MLB_The_Show_23_cover_art.jpg",
            "https://www.youtube.com/results?search_query=MLB+The+Show+23+gameplay", 4.8),

        Game("wwe_2k23","WWE 2K23", Genre.Sports,
            "Wrestling sim with creation suites.",
            "https://cdn.cloudflare.steamstatic.com/steam/apps/1942660/header.jpg",
            "https://www.youtube.com/results?search_query=WWE+2K23+gameplay", 4.1),

        Game("the_crew_motorfest","The Crew Motorfest", Genre.Sports,
            "Car culture festival racing in Hawaii.",
            "https://cdn1.epicgames.com/salesEvent/salesEvent/EGS_TheCrewMotorfest_IvoryTower_S2_1200x1600-c3e5099fc2785803acbb50d9a28e41b3",
            "https://www.youtube.com/results?search_query=The+Crew+Motorfest+gameplay", 4.7),

        )

    fun getGamesBy(genre: Genre) = all.filter { it.genre == genre }
    fun getGame(id: String) = all.find { it.id == id }
    fun allGames(): List<Game> = all
}
