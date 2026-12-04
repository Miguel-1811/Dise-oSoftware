/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import entidades.Administrador;
import entidades.Album;
import entidades.Artista;
import entidades.Cancion;
import entidades.ContenidoMultimedia;
import entidades.Juego;
import entidades.Plan;
import utilidades.Seguridad;

/**
 *
 * @author urias
 */
public final class DatosIniciales {

    private DatosIniciales() {
    }

    public static void cargar() {
        cargarAdministrador();
        cargarPlanes();
        cargarJuegos();
        cargarContenido();
        cargarMusica();
    }

    // ADMINISTRADOR
    private static void cargarAdministrador() {

        AdministradorDAO dao = new AdministradorDAO();

        if (dao.contar() == 0) {

            Administrador a = new Administrador(
                    "Administrador",
                    "General",
                    "Oficina central",
                    "admin",
                    Seguridad.hash("admin123")
            );

            dao.crear(a);
        }
    }

    
    private static void cargarPlanes() {

        PlanDAO dao = new PlanDAO();

        if (dao.contar() > 0) {
            return;
        }

        dao.crear(new Plan(
                "Básico",
                "Mensual",
                99.0,
                1,
                "Gaming con anuncios, 1 pantalla"
        ));

        dao.crear(new Plan(
                "Estándar",
                "Mensual",
                149.0,
                1,
                "Gaming + Streaming HD, 2 pantallas"
        ));

        dao.crear(new Plan(
                "Premium",
                "Mensual",
                199.0,
                1,
                "Todo el catálogo en 4K, 4 pantallas"
        ));

        dao.crear(new Plan(
                "Anual",
                "Anual",
                1499.0,
                12,
                "Plan Premium con 2 meses gratis"
        ));
    }

    
    private static void cargarJuegos() {

        JuegoDAO dao = new JuegoDAO();

        if (dao.contar() > 0) {
            return;
        }

        String[][] datos = {
            {
                "Grand Theft Auto VI",
                "Explora Vice City y el estado de Leonida "
                + "en una aventura de mundo abierto.",
                "Mundo abierto"
            },
            {
                "Rocket League",
                "Compite en partidos de fútbol utilizando "
                + "automóviles propulsados por cohetes.",
                "Deportes"
            },
            {
                "Fortnite",
                "Participa en partidas multijugador, "
                + "eventos y experiencias creativas.",
                "Battle Royale"
            },
            {
                "Minecraft",
                "Construye, explora y sobrevive en "
                + "un mundo de bloques.",
                "Sandbox"
            },
            {
                "EA Sports FC 26",
                "Simulador de fútbol con clubes, "
                + "selecciones y competencias.",
                "Deportes"
            },
            {
                "Call of Duty: Black Ops 7",
                "Videojuego de acción con campaña "
                + "y modalidades multijugador.",
                "Shooter"
            },
            {
                "Valorant",
                "Juego competitivo por equipos con "
                + "personajes de habilidades especiales.",
                "Shooter táctico"
            },
            {
                "Marvel Rivals",
                "Compite en equipos utilizando "
                + "personajes del universo Marvel.",
                "Acción"
            },
            {
                "Red Dead Redemption 2",
                "Aventura de mundo abierto ambientada "
                + "en el viejo oeste estadounidense.",
                "Aventura"
            },
            {
                "Forza Horizon 5",
                "Explora México y participa en "
                + "competencias automovilísticas.",
                "Carreras"
            },
            {
                "Elden Ring",
                "Explora un mundo de fantasía lleno "
                + "de misterios y desafíos.",
                "Rol"
            },
            {
                "Counter-Strike 2",
                "Videojuego competitivo de acción "
                + "y estrategia por equipos.",
                "Shooter táctico"
            },
            {
                "League of Legends",
                "Compite en partidas estratégicas "
                + "utilizando diferentes campeones.",
                "MOBA"
            },
            {
                "Roblox",
                "Explora experiencias interactivas "
                + "creadas por la comunidad.",
                "Sandbox"
            },
            {
                "Clair Obscur: Expedition 33",
                "Aventura de rol por turnos ambientada "
                + "en un mundo de fantasía.",
                "Rol"
            },
            {
                "Death Stranding 2: On the Beach",
                "Aventura de exploración en un mundo "
                + "marcado por fenómenos extraordinarios.",
                "Aventura"
            },
            {
                "Assassin's Creed Shadows",
                "Explora el Japón feudal mediante "
                + "una aventura de acción y sigilo.",
                "Mundo abierto"
            },
            {
                "Monster Hunter Wilds",
                "Explora ecosistemas naturales y "
                + "enfrenta criaturas fantásticas.",
                "Acción y rol"
            }
        };

        for (String[] d : datos) {

            dao.crear(new Juego(
                    d[0],
                    d[1],
                    d[2]
            ));
        }
    }

    
    private static void cargarContenido() {

        ContenidoDAO dao = new ContenidoDAO();

        if (dao.contar() > 0) {
            return;
        }

        String[][] datos = {

            {
                "Dune: Parte Dos",
                "Película",
                "Paul Atreides continúa su viaje "
                + "por el planeta Arrakis."
            },
            {
                "Deadpool & Wolverine",
                "Película",
                "Dos personajes de Marvel se unen "
                + "en una aventura por el multiverso."
            },
            {
                "Intensamente 2",
                "Película",
                "Riley enfrenta nuevas emociones "
                + "durante su adolescencia."
            },
            {
                "Oppenheimer",
                "Película",
                "Historia del físico Robert Oppenheimer "
                + "y su participación en el Proyecto Manhattan."
            },
            {
                "Spider-Man: Across the Spider-Verse",
                "Película",
                "Miles Morales explora diferentes "
                + "universos junto a otros Spider-Man."
            },
            {
                "Interstellar",
                "Película",
                "Un grupo de exploradores viaja "
                + "por el espacio en busca de un nuevo hogar."
            },
            {
                "Una película de Minecraft",
                "Película",
                "Un grupo de personajes llega a "
                + "un extraordinario mundo de bloques."
            },
            {
                "Superman",
                "Película",
                "Clark Kent busca equilibrar su identidad "
                + "humana con su responsabilidad como héroe."
            },
            {
                "F1: La película",
                "Película",
                "Un piloto veterano regresa al mundo "
                + "de la Fórmula 1."
            },
            {
                "Jurassic World: Rebirth",
                "Película",
                "Una expedición explora un territorio "
                + "habitado por dinosaurios."
            },
            {
                "Cómo entrenar a tu dragón",
                "Película",
                "Un joven vikingo desarrolla una "
                + "amistad inesperada con un dragón."
            },
            {
                "The Batman",
                "Película",
                "Batman investiga una serie de "
                + "misterios en Ciudad Gótica."
            },
           
            

            {
                "Stranger Things",
                "Serie",
                "Un grupo de amigos descubre fenómenos "
                + "sobrenaturales en Hawkins."
            },
            {
                "The Last of Us",
                "Serie",
                "Joel y Ellie recorren un mundo "
                + "afectado por una pandemia."
            },
            {
                "Fallout",
                "Serie",
                "Una joven abandona su refugio para "
                + "explorar un mundo posapocalíptico."
            },
            {
                "Wednesday",
                "Serie",
                "Merlina Addams investiga misterios "
                + "en la Academia Nevermore."
            },
            {
                "El juego del calamar",
                "Serie",
                "Un grupo de participantes entra "
                + "en una competencia de supervivencia."
            },
            {
                "The Boys",
                "Serie",
                "Una historia que explora el poder "
                + "y la corrupción de los superhéroes."
            },
            {
                "Arcane",
                "Serie",
                "Dos hermanas enfrentan conflictos "
                + "entre las ciudades de Piltover y Zaun."
            },
            {
                "Severance",
                "Serie",
                "Empleados de una empresa separan "
                + "sus recuerdos laborales y personales."
            },
            {
                "Adolescencia",
                "Serie",
                "Una familia enfrenta las consecuencias "
                + "de una investigación que involucra a su hijo."
            },
          
            

            {
                "Formula 1: Drive to Survive",
                "Documental",
                "Conoce el mundo de la Fórmula 1 "
                + "desde la perspectiva de sus protagonistas."
            },
            {
                "Nuestro planeta",
                "Documental",
                "Explora la biodiversidad y los "
                + "ecosistemas de la Tierra."
            },
            {
                "Beckham",
                "Documental",
                "Un recorrido por la vida y carrera "
                + "del futbolista David Beckham."
            },
            

            {
                "Bluey",
                "Infantil",
                "Las aventuras cotidianas de una "
                + "familia de perros australianos."
            },
            {
                "Elementos",
                "Infantil",
                "Dos personajes de elementos diferentes "
                + "descubren lo que tienen en común."
            },
            {
                "Super Mario Bros: La película",
                "Infantil",
                "Mario y Luigi exploran el Reino Champiñón."
            }
        };

        int i = 1;

        for (String[] d : datos) {

            dao.crear(new ContenidoMultimedia(
                    d[0],
                    d[1],
                    d[2],
                    "https://example.com/video/" + i,
                    true
            ));

            i++;
        }
    }

    
    private static void cargarMusica() {

        ArtistaDAO artistaDAO = new ArtistaDAO();

        if (artistaDAO.contar() > 0) {
            return;
        }

        AlbumDAO albumDAO = new AlbumDAO();
        CancionDAO cancionDAO = new CancionDAO();

        Artista badBunny = artistaDAO.crear(
                new Artista(
                        "Bad Bunny",
                        "Artista puertorriqueño de reguetón, "
                        + "trap latino y música urbana."
                )
        );

        Album dtmf = albumDAO.crear(
                new Album("DeBÍ TiRAR MáS FOToS", 2025)
        );

        crearCancion(cancionDAO,
                "DtMF", 237, "Urbano",
                badBunny, dtmf);

        crearCancion(cancionDAO,
                "BAILE INoLVIDABLE", 367, "Salsa",
                badBunny, dtmf);

        crearCancion(cancionDAO,
                "NUEVAYoL", 183, "Urbano",
                badBunny, dtmf);

        crearCancion(cancionDAO,
                "VOY A LLeVARTE PA PR", 156, "Reguetón",
                badBunny, dtmf);

        crearCancion(cancionDAO,
                "EoO", 204, "Reguetón",
                badBunny, dtmf);

        crearCancion(cancionDAO,
                "WELTiTA", 187, "Alternativo",
                badBunny, dtmf);

        Album verano = albumDAO.crear(
                new Album("Un Verano Sin Ti", 2022)
        );

        crearCancion(cancionDAO,
                "Tití Me Preguntó", 243, "Urbano",
                badBunny, verano);

        crearCancion(cancionDAO,
                "Me Porto Bonito", 178, "Reguetón",
                badBunny, verano);

        crearCancion(cancionDAO,
                "Ojitos Lindos", 258, "Urbano",
                badBunny, verano);

        crearCancion(cancionDAO,
                "Efecto", 213, "Reguetón",
                badBunny, verano);

        
        Artista latinMafia = artistaDAO.crear(
                new Artista(
                        "LATIN MAFIA",
                        "Grupo mexicano que combina pop "
                        + "alternativo, música urbana y R&B."
                )
        );

        Album latinAlbum = albumDAO.crear(
                new Album(
                        "TODOS LOS DÍAS TODO EL DÍA",
                        2024
                )
        );

        crearCancion(cancionDAO,
                "Siento que merezco más", 210,
                "Alternativo", latinMafia, latinAlbum);

        crearCancion(cancionDAO,
                "Me estoy cayendo", 195,
                "Alternativo", latinMafia, latinAlbum);

        crearCancion(cancionDAO,
                "No digas nada", 190,
                "Alternativo", latinMafia, latinAlbum);

        crearCancion(cancionDAO,
                "Yo siempre contesto", 180,
                "Alternativo", latinMafia, latinAlbum);

        Album julieta = albumDAO.crear(
                new Album("Julieta - Single", 2023)
        );

        crearCancion(cancionDAO,
                "Julieta", 230, "Pop alternativo",
                latinMafia, julieta);

        Album patadas = albumDAO.crear(
                new Album("Patadas de Ahogado - Single", 2023)
        );

        crearCancion(cancionDAO,
                "Patadas de Ahogado", 220,
                "Alternativo", latinMafia, patadas);


        Artista nsqk = artistaDAO.crear(
                new Artista(
                        "NSQK",
                        "Artista y productor mexicano que "
                        + "combina R&B, pop y música electrónica."
                )
        );

        Album atp = albumDAO.crear(
                new Album("ATP", 2024)
        );

        crearCancion(cancionDAO,
                "Tarde o Temprano", 190,
                "Alternativo", nsqk, atp);

        crearCancion(cancionDAO,
                "MUBI", 180,
                "Alternativo", nsqk, atp);

        crearCancion(cancionDAO,
                "BOBOMENSOTONTO", 195,
                "Pop alternativo", nsqk, atp);

        crearCancion(cancionDAO,
                "LOVELANGUAGE", 205,
                "R&B", nsqk, atp);

        Album roy = albumDAO.crear(
                new Album("ROY", 2022)
        );

        crearCancion(cancionDAO,
                "Los Alpes", 215,
                "Alternativo", nsqk, roy);

        crearCancion(cancionDAO,
                "De Vez En Cuando", 200,
                "R&B", nsqk, roy);


        Artista rauw = artistaDAO.crear(
                new Artista(
                        "Rauw Alejandro",
                        "Cantante puertorriqueño de "
                        + "reguetón, pop y música urbana."
                )
        );

        Album cosaNuestra = albumDAO.crear(
                new Album("Cosa Nuestra", 2024)
        );

        crearCancion(cancionDAO,
                "Qué Pasaría...", 191,
                "Reguetón", rauw, cosaNuestra);

        crearCancion(cancionDAO,
                "Todo de Ti", 199,
                "Pop", rauw,
                albumDAO.crear(new Album("VICE VERSA", 2021)));

        crearCancion(cancionDAO,
                "Touching The Sky", 180,
                "Pop", rauw, cosaNuestra);

        crearCancion(cancionDAO,
                "Déjame Entrar", 240,
                "Urbano", rauw, cosaNuestra);


        Artista feid = artistaDAO.crear(
                new Artista(
                        "Feid",
                        "Cantante y compositor colombiano "
                        + "de reguetón y música urbana."
                )
        );

        Album ferxxocalipsis = albumDAO.crear(
                new Album("FERXXOCALIPSIS", 2023)
        );

        crearCancion(cancionDAO,
                "LUNA", 196,
                "Reguetón", feid, ferxxocalipsis);

        crearCancion(cancionDAO,
                "CLASSY 101", 195,
                "Reguetón", feid,
                albumDAO.crear(
                        new Album("CLASSY 101 - Single", 2023)
                ));

        crearCancion(cancionDAO,
                "Alakran", 216,
                "Reguetón", feid, ferxxocalipsis);


        Artista humbe = artistaDAO.crear(
                new Artista(
                        "HUMBE",
                        "Cantante y compositor mexicano "
                        + "de pop y música alternativa."
                )
        );

        Album esencia = albumDAO.crear(
                new Album("ESENCIA", 2023)
        );

        crearCancion(cancionDAO,
                "fantasmas", 370,
                "Pop", humbe, esencia);

        crearCancion(cancionDAO,
                "el poeta", 200,
                "Pop", humbe,
                albumDAO.crear(new Album("ENTROPÍA", 2021)));


        Artista weeknd = artistaDAO.crear(
                new Artista(
                        "The Weeknd",
                        "Cantante canadiense reconocido "
                        + "por su música pop y R&B."
                )
        );

        Album hurryUp = albumDAO.crear(
                new Album("Hurry Up Tomorrow", 2025)
        );

        crearCancion(cancionDAO,
                "Timeless", 256,
                "R&B", weeknd, hurryUp);

        crearCancion(cancionDAO,
                "São Paulo", 301,
                "Electrónica", weeknd, hurryUp);

        Album afterHours = albumDAO.crear(
                new Album("After Hours", 2020)
        );

        crearCancion(cancionDAO,
                "Blinding Lights", 200,
                "Pop", weeknd, afterHours);

        crearCancion(cancionDAO,
                "Save Your Tears", 215,
                "Pop", weeknd, afterHours);


        Artista billie = artistaDAO.crear(
                new Artista(
                        "Billie Eilish",
                        "Cantante estadounidense de "
                        + "pop alternativo."
                )
        );

        Album hitMe = albumDAO.crear(
                new Album("HIT ME HARD AND SOFT", 2024)
        );

        crearCancion(cancionDAO,
                "BIRDS OF A FEATHER", 210,
                "Pop", billie, hitMe);

        crearCancion(cancionDAO,
                "CHIHIRO", 303,
                "Alternativo", billie, hitMe);

        crearCancion(cancionDAO,
                "WILDFLOWER", 261,
                "Pop", billie, hitMe);


        Artista pesoPluma = artistaDAO.crear(
                new Artista(
                        "Peso Pluma",
                        "Cantante mexicano de música "
                        + "regional y corridos tumbados."
                )
        );

        Album exodo = albumDAO.crear(
                new Album("ÉXODO", 2024)
        );

        crearCancion(cancionDAO,
                "LA DURANGO", 260,
                "Regional mexicano", pesoPluma, exodo);

        crearCancion(cancionDAO,
                "VINO TINTO", 245,
                "Regional mexicano", pesoPluma, exodo);


        Artista juniorH = artistaDAO.crear(
                new Artista(
                        "Junior H",
                        "Cantante mexicano de corridos "
                        + "tumbados y música regional."
                )
        );

        Album sadBoyz = albumDAO.crear(
                new Album("$AD BOYZ 4 LIFE II", 2023)
        );

        crearCancion(cancionDAO,
                "Y LLORO", 179,
                "Regional mexicano", juniorH, sadBoyz);

        crearCancion(cancionDAO,
                "ROCKSTAR", 220,
                "Regional mexicano", juniorH, sadBoyz);
    }


    private static void crearCancion(
            CancionDAO dao,
            String titulo,
            int segundos,
            String genero,
            Artista artista,
            Album album) {

        Cancion c = new Cancion(
                titulo,
                segundos,
                genero
        );

        c.setArtista(artista);
        c.setAlbum(album);

        dao.crear(c);
    }
}
