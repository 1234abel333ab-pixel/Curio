package com.example.data

object CurriculumContent {

  val lessons: List<Lesson> = listOf(
    // SCIENCE & SPACE
    Lesson(
      id = "sci_stars",
      subject = SubjectId.SCIENCE,
      title = "How Stars Forge Elements",
      subtitle = "From hydrogen clouds to the carbon in your bones",
      minutes = 4,
      difficulty = "Beginner",
      xpReward = 40,
      steps = listOf(
        LessonStep(
          title = "Gravity Ignites a Core",
          body = "A star begins inside a vast, cold cloud of hydrogen gas. As gravity pulls trillions of tons of gas inward, the core heats to millions of degrees until atoms collide violently enough to fuse.",
          keyIdea = "Nuclear fusion joins lighter atomic nuclei into heavier ones, releasing immense energy that balances gravity.",
          example = "Inside our Sun, roughly 600 million tons of hydrogen fuse into helium every single second.",
        ),
        LessonStep(
          title = "Cosmic Alchemy in Giants",
          body = "When a massive star exhausts its hydrogen fuel, its core squeezes tighter and hotter. Helium fuses into carbon, carbon into neon and oxygen, building concentric layers like an onion right up to iron.",
          keyIdea = "Iron marks the turning point: fusing iron absorbs energy instead of releasing it.",
          funFact = "The calcium in your teeth and the iron carrying oxygen in your blood were literally assembled inside ancient stars.",
        ),
        LessonStep(
          title = "Supernovae Seed New Worlds",
          body = "Without outward fusion pressure, a massive star collapses in milliseconds and rebounds in a supernova. That extreme burst forges elements heavier than iron—such as gold, silver, and iodine—and scatters them across space.",
          keyIdea = "Every new generation of planets inherits richer chemical building blocks from earlier stars.",
          checkQuestion = "Why does a massive star stop producing net energy once its core fills with iron?",
          checkOptions = listOf(
            "Iron is too cold to react",
            "Fusing iron absorbs energy instead of releasing it",
            "Iron floats out to the star's surface",
            "Gravity switches off around iron",
          ),
          checkCorrectIndex = 1,
          checkExplanation = "Fusing elements lighter than iron gives off energy; fusing iron consumes energy, triggering collapse.",
        ),
      ),
    ),
    Lesson(
      id = "sci_dna",
      subject = SubjectId.SCIENCE,
      title = "The Architecture of DNA",
      subtitle = "How a four-letter alphabet encodes living organisms",
      minutes = 4,
      difficulty = "Beginner",
      xpReward = 40,
      steps = listOf(
        LessonStep(
          title = "A Twisted Ladder",
          body = "DNA consists of two long sugar-phosphate backbones coiled into a double helix. Connecting the rails are chemical rungs called base pairs, held together by gentle hydrogen bonds so the strands can unzip when needed.",
          keyIdea = "The double helix protects delicate genetic code while remaining easy to open and copy.",
          funFact = "If you uncoiled all the DNA inside a single human cell, it would stretch about two meters long.",
        ),
        LessonStep(
          title = "Strict Pairing Rules",
          body = "DNA uses only four chemical letters: Adenine (A), Thymine (T), Cytosine (C), and Guanine (G). A always pairs with T, and C always pairs with G, meaning one strand completely determines the other.",
          keyIdea = "Complementary pairing gives cells a built-in backup copy every time they divide.",
          example = "If one segment reads A–T–G–C, the opposite strand automatically reads T–A–C–G.",
        ),
        LessonStep(
          title = "From Code to Protein",
          body = "Cells read DNA in three-letter words called codons. Each codon signals a specific amino acid, which chains together and folds into the molecular machines—proteins—that run your body.",
          keyIdea = "Genes are recipes for proteins; proteins do the physical and chemical work of life.",
          checkQuestion = "Which base always pairs with Cytosine (C) in DNA?",
          checkOptions = listOf("Adenine (A)", "Thymine (T)", "Guanine (G)", "Uracil (U)"),
          checkCorrectIndex = 2,
          checkExplanation = "Cytosine (C) pairs exclusively with Guanine (G), forming three hydrogen bonds.",
        ),
      ),
    ),
    Lesson(
      id = "sci_seasons",
      subject = SubjectId.SCIENCE,
      title = "Why Seasons Actually Happen",
      subtitle = "Clearing up the distance myth with geometry",
      minutes = 3,
      difficulty = "Foundational",
      xpReward = 35,
      steps = listOf(
        LessonStep(
          title = "It Is Not About Distance",
          body = "Many people assume summer happens when Earth is closest to the Sun. Surprisingly, Earth reaches its closest point (perihelion) in early January—right in the middle of Northern Hemisphere winter.",
          keyIdea = "Earth's orbit is nearly circular; distance changes account for only a tiny fraction of temperature shifts.",
        ),
        LessonStep(
          title = "The 23.5° Tilt",
          body = "Earth spins on an axis tilted about 23.5 degrees relative to its orbital plane. As Earth journeys around the Sun, the North Pole leans toward the Sun for half the year and away for the other half.",
          keyIdea = "Axial tilt determines both daylight length and the angle at which sunlight hits the ground.",
          example = "Flashlight test: shine a beam straight down for a bright concentrated spot; tilt it sideways and the same energy spreads thinly.",
        ),
        LessonStep(
          title = "Opposite Hemispheres",
          body = "Because the tilt stays pointed in the same direction relative to the stars, when the Northern Hemisphere enjoys long, direct June sunlight, the Southern Hemisphere experiences shorter, cooler winter days.",
          keyIdea = "Summer in one hemisphere always coincides with winter in the opposite hemisphere.",
          checkQuestion = "What is the primary cause of Earth's seasons?",
          checkOptions = listOf(
            "Changes in the Sun's brightness",
            "Earth's 23.5° axial tilt",
            "The pull of the Moon",
            "Earth's strongly oval orbit",
          ),
          checkCorrectIndex = 1,
          checkExplanation = "Axial tilt changes the angle and duration of sunlight reaching each hemisphere throughout the year.",
        ),
      ),
    ),

    // WORLD HISTORY
    Lesson(
      id = "his_silk_road",
      subject = SubjectId.HISTORY,
      title = "The Silk Road Exchange",
      subtitle = "More than a highway for fabric—an engine of ideas",
      minutes = 4,
      difficulty = "Beginner",
      xpReward = 40,
      steps = listOf(
        LessonStep(
          title = "A Network, Not One Road",
          body = "Beginning around 130 BCE during the Han Dynasty, merchants linked oasis towns across Central Asia, Persia, India, and the Mediterranean. Most travelers walked only one leg, passing goods like a relay baton.",
          keyIdea = "The Silk Road was a branching web of land and sea routes connecting entire civilizations.",
          example = "Camels carried silk, tea, and porcelain westward while horses, glass, and wool traveled eastward.",
        ),
        LessonStep(
          title = "Ideas Traveled Even Faster",
          body = "Alongside spices and precious stones moved technologies that reshaped societies: papermaking, compasses, algebraic notation, astronomy, and artistic motifs blending Greek, Persian, and Buddhist styles.",
          keyIdea = "Trade routes accelerated cultural exchange far more than conquest alone.",
          funFact = "The term 'Silk Road' was coined in 1877 by German geographer Ferdinand von Richthofen—centuries after its peak.",
        ),
        LessonStep(
          title = "Oasis Cities as Gateways",
          body = "Hubs like Samarkand and Dunhuang flourished with libraries, observatories, and caravanserais—fortified inns where traders rested, traded currencies, and shared maps and stories.",
          keyIdea = "Shared infrastructure turned long-distance risk into sustained prosperity.",
          checkQuestion = "How did most goods travel across the entire Silk Road?",
          checkOptions = listOf(
            "By a single merchant on a nonstop trip",
            "Passed through chains of regional intermediaries",
            "Flown by carrier pigeons",
            "Carried solely along one paved Roman road",
          ),
          checkCorrectIndex = 1,
          checkExplanation = "Few people traveled end to end; goods changed hands across oasis markets in relay stages.",
        ),
      ),
    ),
    Lesson(
      id = "his_printing",
      subject = SubjectId.HISTORY,
      title = "The Printing Press Revolution",
      subtitle = "How movable type unlocked widespread literacy",
      minutes = 4,
      difficulty = "Beginner",
      xpReward = 40,
      steps = listOf(
        LessonStep(
          title = "Before Movable Metal Type",
          body = "Copying a single book by hand took skilled scribes months or years, making books rare luxury items. Woodblock printing already existed in East Asia, and Bi Sheng pioneered ceramic movable type in China around 1040 CE.",
          keyIdea = "Speeding up replication transformed knowledge from scarce treasure into an everyday tool.",
        ),
        LessonStep(
          title = "Gutenberg's Practical System",
          body = "In the 1440s, Johannes Gutenberg combined durable lead-tin-antimony metal type, oil-based ink, and a wooden screw press adapted from winemaking. Printers could rearrange letters quickly and produce hundreds of crisp pages per day.",
          keyIdea = "Breakthrough innovations often combine several existing ideas into one reliable workflow.",
          funFact = "Within 50 years of Gutenberg's press, Europe went from tens of thousands of hand-copied books to millions of printed volumes.",
        ),
        LessonStep(
          title = "Waves of Change",
          body = "Cheaper books enabled scientists to verify each other's diagrams, standardized local languages, and allowed ordinary citizens to debate new ideas across borders.",
          keyIdea = "When the cost of sharing ideas drops sharply, discovery compounds rapidly.",
          checkQuestion = "Which earlier craft inspired the mechanical design of Gutenberg's screw press?",
          checkOptions = listOf("Windmill sails", "Wine and olive presses", "Ship rudders", "Church bells"),
          checkCorrectIndex = 1,
          checkExplanation = "Gutenberg adapted the sturdy wooden screw press used in winemaking to apply even pressure onto paper.",
        ),
      ),
    ),
    Lesson(
      id = "his_navigation",
      subject = SubjectId.HISTORY,
      title = "Navigating by Sun & Stars",
      subtitle = "How sailors measured an unmarked ocean",
      minutes = 3,
      difficulty = "Intermediate",
      xpReward = 45,
      steps = listOf(
        LessonStep(
          title = "Finding Latitude with the Sky",
          body = "Early navigators measured the angle between the horizon and the North Star (or the noon Sun) using instruments like the astrolabe and sextant. The higher the star appeared, the farther north they were.",
          keyIdea = "Latitude (north-south position) can be read directly from the angle of celestial bodies.",
        ),
        LessonStep(
          title = "The Longitude Puzzle",
          body = "Measuring east-west position (longitude) proved vastly harder because Earth rotates 15 degrees every hour. Knowing your local noon is easy; knowing the exact time back at your home port on a pitching ship was a centuries-old challenge.",
          keyIdea = "Longitude is fundamentally a problem of accurate timekeeping.",
          example = "If local noon happens two hours later than your home port's noon, you are roughly 30 degrees west of home.",
        ),
        LessonStep(
          title = "The Marine Chronometer",
          body = "In the 1700s, clockmaker John Harrison spent decades building sea-worthy chronometers resistant to rocking waves, humidity, and shifting temperatures—finally allowing safe global charts.",
          keyIdea = "Precision instruments turned open oceans from guesswork into mapped highways.",
          checkQuestion = "Why did solving the longitude problem require an accurate clock?",
          checkOptions = listOf(
            "To measure ocean depth",
            "Because Earth rotates 15° each hour",
            "To predict wind speed",
            "To track whale migrations",
          ),
          checkCorrectIndex = 1,
          checkExplanation = "Comparing local noon against a reference port's time reveals how many degrees east or west you have traveled.",
        ),
      ),
    ),

    // MATH & LOGIC
    Lesson(
      id = "log_fibonacci",
      subject = SubjectId.LOGIC,
      title = "Fibonacci & the Golden Spiral",
      subtitle = "Simple addition hiding inside sunflowers and shells",
      minutes = 4,
      difficulty = "Beginner",
      xpReward = 40,
      steps = listOf(
        LessonStep(
          title = "Add the Previous Two",
          body = "Start with 0 and 1, then add the last two numbers to generate the next: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34… Introduced to Europe by Leonardo of Pisa (Fibonacci) in 1202, this sequence had been studied centuries earlier in Indian poetry metrics.",
          keyIdea = "A tiny recursive rule can produce endlessly growing elegance.",
        ),
        LessonStep(
          title = "Approaching the Golden Ratio",
          body = "Divide each Fibonacci number by the one right before it: 5/3 = 1.667, 8/5 = 1.600, 13/8 = 1.625, 21/13 = 1.615. The ratios oscillate closer and closer to phi (φ ≈ 1.61803…).",
          keyIdea = "Growth patterns in discrete steps converge smoothly onto the golden ratio.",
          funFact = "Count the clockwise and counter-clockwise spirals on a pinecone or sunflower—almost always two consecutive Fibonacci numbers!",
        ),
        LessonStep(
          title = "Packing Efficiency in Nature",
          body = "Plants arrange leaves and seeds at the golden angle (about 137.5°) so new sprouts rarely shadow older ones directly beneath them, maximizing sunlight and space.",
          keyIdea = "Nature often favors simple mathematical rules that solve physical optimization problems.",
          checkQuestion = "What number comes immediately after 13, 21, 34 in the Fibonacci sequence?",
          checkOptions = listOf("47", "55", "63", "68"),
          checkCorrectIndex = 1,
          checkExplanation = "21 + 34 = 55. Each term equals the sum of the two terms before it.",
        ),
      ),
    ),
    Lesson(
      id = "log_birthday",
      subject = SubjectId.LOGIC,
      title = "Probability & the Birthday Paradox",
      subtitle = "Why intuition misjudges pairs in a crowd",
      minutes = 4,
      difficulty = "Intermediate",
      xpReward = 45,
      steps = listOf(
        LessonStep(
          title = "A Surprising Question",
          body = "How many random people must stand in a room for there to be at least a 50% chance that two of them share a birthday? Most guesses hover around 180—half of 365.",
          keyIdea = "The actual answer is just 23 people.",
        ),
        LessonStep(
          title = "Counting Pairs, Not People",
          body = "You are not asking if someone shares *your* birthday—you are comparing every possible pair in the room. With 23 people, there are 253 unique handshakes (23 × 22 ÷ 2), giving 253 separate chances for a match.",
          keyIdea = "The number of pairs grows quadratically as a group gets larger.",
          example = "In a room of 50 people, there are 1,225 unique pairs—pushing the match probability past 97%.",
        ),
        LessonStep(
          title = "Flip the Problem",
          body = "Mathematicians compute the easier opposite: the chance everyone has a *different* birthday. Multiply 365/365 × 364/365 × 363/365… down 23 steps. That drops below 0.50, meaning a match exceeds 50%!",
          keyIdea = "Solving for the complement ('no matches') often makes probability effortless.",
          checkQuestion = "With just 23 people in a room, roughly how many unique pairs exist?",
          checkOptions = listOf("23", "46", "253", "365"),
          checkCorrectIndex = 2,
          checkExplanation = "Each of 23 people pairs with 22 others, divided by 2 to avoid double-counting: (23 × 22) / 2 = 253.",
        ),
      ),
    ),
    Lesson(
      id = "log_bridges",
      subject = SubjectId.LOGIC,
      title = "Graph Theory & Seven Bridges",
      subtitle = "The puzzle in Königsberg that invented modern networks",
      minutes = 3,
      difficulty = "Intermediate",
      xpReward = 45,
      steps = listOf(
        LessonStep(
          title = "The Sunday Walk Puzzle",
          body = "In 1736, residents of Königsberg wondered if they could walk across all seven city bridges exactly once without retracing a step or swimming.",
          keyIdea = "Leonhard Euler realized geography did not matter—only how landmasses connected.",
        ),
        LessonStep(
          title = "Nodes and Edges",
          body = "Euler simplified each landmass into a dot (node) and each bridge into a line (edge). To pass through a middle dot without getting trapped, every entrance bridge needs an exit bridge—an even number of connections.",
          keyIdea = "A continuous path exists only if zero or two nodes have an odd number of edges.",
          example = "GPS routing, social networks, and electrical circuits all run on Euler's graph abstraction today.",
        ),
        LessonStep(
          title = "Why It Was Impossible",
          body = "All four landmasses in Königsberg had an odd number of bridges (3, 3, 3, and 5). Proving the impossibility founded topology and modern graph theory.",
          keyIdea = "Abstracting away clutter reveals the hidden structure of a problem.",
          checkQuestion = "To trace every edge once and return to the start, how many nodes may have an odd degree?",
          checkOptions = listOf("Zero", "Two", "Four", "Any number"),
          checkCorrectIndex = 0,
          checkExplanation = "A closed Eulerian circuit requires every single node to have an even number of edges so each entry has an exit.",
        ),
      ),
    ),

    // LITERATURE & ARTS
    Lesson(
      id = "art_thirds",
      subject = SubjectId.ARTS,
      title = "The Rule of Thirds",
      subtitle = "Why off-center compositions feel effortlessly alive",
      minutes = 3,
      difficulty = "Foundational",
      xpReward = 35,
      steps = listOf(
        LessonStep(
          title = "Divide the Canvas",
          body = "Imagine sketching two evenly spaced horizontal lines and two vertical lines across a photograph or painting, forming a tidy tic-tac-toe grid of nine equal rectangles.",
          keyIdea = "Placing focal subjects near intersections creates natural balance and movement.",
        ),
        LessonStep(
          title = "Energy Over Symmetry",
          body = "Dead-center framing feels formal and still—wonderful for symmetry or architecture. Shifting a lighthouse or horizon to a third line gives the viewer's eye room to wander and makes space feel expansive.",
          keyIdea = "Negative space guides attention just as powerfully as the subject itself.",
          example = "When photographing a sunset over water, place the horizon along the lower third to highlight a dramatic sky.",
        ),
        LessonStep(
          title = "Know When to Break It",
          body = "Like any compositional guideline, the rule of thirds is a reliable compass rather than a rigid law. Once you see how weight balances across a frame, you can choose symmetry intentionally for bold impact.",
          keyIdea = "Master the guideline first so every departure feels purposeful.",
          checkQuestion = "Where do the strongest focal points sit in the rule of thirds?",
          checkOptions = listOf(
            "In the outer corner edges",
            "On the four grid intersections",
            "Strictly at the bottom margin",
            "Inside the exact dead center",
          ),
          checkCorrectIndex = 1,
          checkExplanation = "The four 'power points' where horizontal and vertical thirds cross naturally draw the viewer's gaze.",
        ),
      ),
    ),
    Lesson(
      id = "art_hero",
      subject = SubjectId.ARTS,
      title = "The Hero's Journey",
      subtitle = "The timeless narrative arc linking myths to modern cinema",
      minutes = 4,
      difficulty = "Beginner",
      xpReward = 40,
      steps = listOf(
        LessonStep(
          title = "Departure from the Familiar",
          body = "Scholar Joseph Campbell observed that stories across centuries share a circular rhythm. A protagonist starts in an Ordinary World, receives a Call to Adventure, and steps across a threshold into the unknown.",
          keyIdea = "Story tension begins the moment comfort gives way to curiosity or necessity.",
        ),
        LessonStep(
          title = "Trials & Transformation",
          body = "Inside the special world, heroes meet mentors, forge allies, and face escalating setbacks. The lowest crisis forces a change not just in strategy, but in character and self-belief.",
          keyIdea = "External quests endure because they mirror inner personal growth.",
          example = "Notice how classic tales—from The Odyssey to modern animated adventures—pair a tangible goal with an emotional lesson.",
        ),
        LessonStep(
          title = "The Changed Return",
          body = "After overcoming the central ordeal, the hero returns home carrying new wisdom, perspective, or a gift that benefits their community—completing the circle.",
          keyIdea = "A satisfying ending shows the familiar world through transformed eyes.",
          checkQuestion = "What completes the circular arc of the Hero's Journey?",
          checkOptions = listOf(
            "Staying forever in the unknown land",
            "Returning home transformed with new insight",
            "Never facing any allies or mentors",
            "Resetting events so nothing changed",
          ),
          checkCorrectIndex = 1,
          checkExplanation = "The return highlights how the journey permanently reshaped the protagonist and benefits their world.",
        ),
      ),
    ),
    Lesson(
      id = "art_color",
      subject = SubjectId.ARTS,
      title = "Color Harmony & Warmth",
      subtitle = "How painters evoke mood using temperature and contrast",
      minutes = 4,
      difficulty = "Beginner",
      xpReward = 40,
      steps = listOf(
        LessonStep(
          title = "Warm vs. Cool Hues",
          body = "On the classic color wheel, reds, oranges, and yellows read as warm—evoking sunlight, hearth fire, and proximity. Blues, teals, and violets read as cool—suggesting calm water, evening air, and distance.",
          keyIdea = "Warm colors feel closer to the eye; cool colors gently recede into depth.",
        ),
        LessonStep(
          title = "Complementary Energy",
          body = "Colors sitting directly opposite each other on the wheel—like teal and terracotta, or ochre and deep blue—create vibrant visual contrast without clashing when one dominates and the other acts as an accent.",
          keyIdea = "Let one color family lead (60–70%) so accents pop instead of competing.",
          funFact = "That exact calm-teal and warm-terracotta balance powers the editorial palette you are reading inside Curio right now!",
        ),
        LessonStep(
          title = "Analogous Serenity",
          body = "Neighboring hues (like sage green, warm yellow, and amber) blend smoothly with low friction—ideal for serene landscapes, posters, and relaxing reading environments.",
          keyIdea = "Value (lightness vs. darkness) carries readability even more than hue.",
          checkQuestion = "Which color relationship gives the strongest visual pop for a small accent?",
          checkOptions = listOf("Monochromatic", "Complementary", "Achromatic", "Random"),
          checkCorrectIndex = 1,
          checkExplanation = "Complementary hues sit opposite one another on the color wheel, maximizing mutual contrast.",
        ),
      ),
    ),
  )

  val flashcards: List<Flashcard> = listOf(
    // Science
    Flashcard("fc_s1", SubjectId.SCIENCE, "Nuclear Fusion", "Joining lighter atomic nuclei (like hydrogen) into heavier ones (like helium), releasing vast energy.", "Think: 'fuse' = melt together to power a star."),
    Flashcard("fc_s2", SubjectId.SCIENCE, "DNA Base Pairing Rule", "Adenine (A) pairs with Thymine (T); Cytosine (C) pairs with Guanine (G).", "Mnemonic: Apples in the Tree, Cars in the Garage."),
    Flashcard("fc_s3", SubjectId.SCIENCE, "Codon", "A sequence of three DNA/RNA nucleotides that specifies a single amino acid.", "A 3-letter 'word' in the genetic sentence."),
    Flashcard("fc_s4", SubjectId.SCIENCE, "Earth's Axial Tilt", "23.5° relative to its orbital plane—the true driver of seasons.", "Tilt changes sunlight angle, not distance."),
    Flashcard("fc_s5", SubjectId.SCIENCE, "Supernova", "The explosive rebound of a collapsing massive star that seeds the universe with heavy elements.", "Cosmic factory for gold, silver, and iron."),
    // History
    Flashcard("fc_h1", SubjectId.HISTORY, "Caravanserai", "A fortified roadside inn along trade routes where caravans rested, exchanged goods, and shared news.", "The medieval highway service hub."),
    Flashcard("fc_h2", SubjectId.HISTORY, "Movable Type", "Reusable individual character blocks that could be rearranged to print many different pages.", "Pioneered in ceramic by Bi Sheng; popularized in metal by Gutenberg."),
    Flashcard("fc_h3", SubjectId.HISTORY, "Astrolabe", "An ancient instrument measuring star and sun altitudes to determine latitude and local time.", "A brass pocket sky-calculator."),
    Flashcard("fc_h4", SubjectId.HISTORY, "Marine Chronometer", "A rugged precision timepiece engineered to keep reference port time at sea, unlocking longitude.", "15° of Earth rotation = 1 hour of clock difference."),
    Flashcard("fc_h5", SubjectId.HISTORY, "Silk Road", "An interconnected web of overland and maritime trade routes linking East Asia and the Mediterranean.", "Traded paper, math, and art—not just silk."),
    // Logic
    Flashcard("fc_l1", SubjectId.LOGIC, "Fibonacci Sequence", "0, 1, 1, 2, 3, 5, 8, 13, 21… where each term is the sum of the two before it.", "Found in pinecone spirals and sunflower seeds."),
    Flashcard("fc_l2", SubjectId.LOGIC, "Golden Ratio (φ)", "Approximately 1.618, approached by dividing consecutive Fibonacci numbers.", "Pairs closely with the 137.5° golden angle in plants."),
    Flashcard("fc_l3", SubjectId.LOGIC, "Birthday Paradox", "Only 23 random people yield over a 50% chance that two share a birthday.", "Count pairs: 23 × 22 ÷ 2 = 253 comparisons."),
    Flashcard("fc_l4", SubjectId.LOGIC, "Complement Rule", "P(event) = 1 − P(opposite event). Often turns messy math into one clean product.", "Ask 'what is the chance of zero matches?'"),
    Flashcard("fc_l5", SubjectId.LOGIC, "Eulerian Circuit", "A closed graph path crossing every edge exactly once; requires all nodes to have even degree.", "Every entrance bridge needs an exit bridge."),
    // Arts
    Flashcard("fc_a1", SubjectId.ARTS, "Rule of Thirds", "Dividing a frame into a 3×3 grid and placing focal points along the intersections.", "Off-center tension feels naturally dynamic."),
    Flashcard("fc_a2", SubjectId.ARTS, "Negative Space", "The open, uncluttered area surrounding a subject that directs the eye and creates calm.", "Silence is part of music; blank space is part of art."),
    Flashcard("fc_a3", SubjectId.ARTS, "Hero's Journey", "Three broad phases: Departure, Initiation (trials), and a transformed Return.", "Outer adventure reveals inner growth."),
    Flashcard("fc_a4", SubjectId.ARTS, "Complementary Colors", "Hues positioned opposite each other on the color wheel for high visual contrast.", "Example: botanical teal + warm terracotta."),
    Flashcard("fc_a5", SubjectId.ARTS, "Analogous Palette", "Adjacent hues on the color wheel that blend harmoniously for serene moods.", "Example: sage green, warm yellow, and ochre."),
  )

  val quizQuestions: List<QuizQuestion> = listOf(
    // Science
    QuizQuestion("q_s1", SubjectId.SCIENCE, "Which process powers the light and heat of a main-sequence star like our Sun?", listOf("Nuclear fission of uranium", "Chemical burning of oxygen", "Nuclear fusion of hydrogen into helium", "Static friction in space"), 2, "Stars squeeze hydrogen nuclei so tightly that they fuse into helium, releasing enormous energy."),
    QuizQuestion("q_s2", SubjectId.SCIENCE, "Which element marks the core limit where fusion stops producing net energy?", listOf("Carbon", "Iron", "Neon", "Helium"), 1, "Fusing iron consumes energy rather than releasing it, triggering rapid gravitational collapse."),
    QuizQuestion("q_s3", SubjectId.SCIENCE, "If one strand of DNA reads C–A–T–G, what is the complementary strand?", listOf("G–T–A–C", "A–C–G–T", "C–A–T–G", "T–G–C–A"), 0, "C pairs with G and A pairs with T, yielding G–T–A–C."),
    QuizQuestion("q_s4", SubjectId.SCIENCE, "When Earth is closest to the Sun (early January), what season is it in the Northern Hemisphere?", listOf("Peak Summer", "Autumn Equinox", "Winter", "Late Spring"), 2, "Seasons come from Earth's 23.5° axial tilt, not minor changes in orbital distance."),
    QuizQuestion("q_s5", SubjectId.SCIENCE, "How many DNA letters make up a single codon?", listOf("Two", "Three", "Four", "Six"), 1, "Cells read DNA triplets (codons) of three bases to specify each amino acid."),
    // History
    QuizQuestion("q_h1", SubjectId.HISTORY, "Who pioneered ceramic movable type in China around 1040 CE?", listOf("Bi Sheng", "Marco Polo", "Euclid", "Ibn Battuta"), 0, "Bi Sheng invented reusable clay movable type roughly four centuries before Gutenberg's metal press."),
    QuizQuestion("q_h2", SubjectId.HISTORY, "What role did caravanserais play along the Silk Road?", listOf("Naval shipyards", "Inns where traders rested and exchanged goods", "Royal tombs", "Paper mills"), 1, "Caravanserais offered safe shelter, fresh water, currency exchange, and market space."),
    QuizQuestion("q_h3", SubjectId.HISTORY, "Which measurement could early sailors find using the North Star's height above the horizon?", listOf("Longitude", "Water salinity", "Latitude", "Barometric pressure"), 2, "The angle of Polaris above the horizon closely equals your northern latitude."),
    QuizQuestion("q_h4", SubjectId.HISTORY, "How many degrees does Earth rotate in one hour?", listOf("5°", "15°", "30°", "45°"), 1, "360 degrees divided by 24 hours equals 15 degrees per hour."),
    QuizQuestion("q_h5", SubjectId.HISTORY, "Who invented the precision marine chronometer that solved longitude at sea?", listOf("Johannes Gutenberg", "John Harrison", "Galileo Galilei", "Ferdinand Magellan"), 1, "Clockmaker John Harrison designed seaworthy chronometers accurate across months of ocean travel."),
    // Logic
    QuizQuestion("q_l1", SubjectId.LOGIC, "What is the next number in the Fibonacci sequence: 5, 8, 13, 21, ___?", listOf("29", "32", "34", "42"), 2, "Adding the last two terms gives 13 + 21 = 34."),
    QuizQuestion("q_l2", SubjectId.LOGIC, "Dividing consecutive Fibonacci numbers gets closer and closer to which constant?", listOf("Pi (3.1415…)", "Golden Ratio (1.618…)", "Euler's e (2.718…)", "Square root of 2"), 1, "Ratios like 21/13 and 34/21 oscillate toward phi (φ ≈ 1.618)."),
    QuizQuestion("q_l3", SubjectId.LOGIC, "Roughly how many random people are needed for a >50% chance of a shared birthday?", listOf("23", "50", "92", "183"), 0, "With 23 people there are 253 unique pairs, pushing the match probability just past 50.7%."),
    QuizQuestion("q_l4", SubjectId.LOGIC, "In Euler's Seven Bridges problem, what feature determined whether a walk was possible?", listOf("Length of the bridges", "Color of the river", "Number of connections (degree) at each landmass", "Compass direction"), 2, "Only nodes with an even degree let you enter and exit without leaving a bridge unused."),
    QuizQuestion("q_l5", SubjectId.LOGIC, "What is the golden angle plants often use to arrange leaves without shading each other?", listOf("45°", "90°", "137.5°", "180°"), 2, "Dividing a 360° circle by the golden ratio produces roughly 137.5°."),
    // Arts
    QuizQuestion("q_a1", SubjectId.ARTS, "In the rule of thirds, the frame is divided into how many equal rectangles?", listOf("Four", "Six", "Nine", "Twelve"), 2, "Two horizontal lines and two vertical lines create a balanced 3×3 grid of nine regions."),
    QuizQuestion("q_a2", SubjectId.ARTS, "Which term describes the quiet, empty area framing the main subject?", listOf("Chiaroscuro", "Negative space", "Perspective", "Impasto"), 1, "Negative space gives the eye breathing room and strengthens focal clarity."),
    QuizQuestion("q_a3", SubjectId.ARTS, "Who popularized the comparative mythology concept of the Hero's Journey?", listOf("Joseph Campbell", "Leonardo da Vinci", "Pablo Picasso", "Virginia Woolf"), 0, "Campbell mapped the recurring departure-initiation-return arc across world myths."),
    QuizQuestion("q_a4", SubjectId.ARTS, "Which pair represents complementary colors?", listOf("Red and orange", "Blue and teal", "Teal and terracotta", "Yellow and lime"), 2, "Teal (blue-green) and terracotta (red-orange) sit opposite each other on the color wheel."),
    QuizQuestion("q_a5", SubjectId.ARTS, "In visual perception, how do warm colors behave compared with cool colors?", listOf("Warm colors tend to feel closer", "Cool colors always feel brighter", "Warm colors shrink shapes", "Cool colors vibrate faster"), 0, "Reds, oranges, and ambers visually advance, while blues and teals gently recede into depth."),
  )

  fun lessonById(id: String): Lesson? = lessons.firstOrNull { it.id == id }
  fun lessonsFor(subject: SubjectId): List<Lesson> = lessons.filter { it.subject == subject }
  fun flashcardsFor(subject: SubjectId?): List<Flashcard> =
    if (subject == null) flashcards else flashcards.filter { it.subject == subject }
  fun quizFor(subject: SubjectId?): List<QuizQuestion> =
    if (subject == null) quizQuestions.shuffled().take(8)
    else quizQuestions.filter { it.subject == subject }
}
