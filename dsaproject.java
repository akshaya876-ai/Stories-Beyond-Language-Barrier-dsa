
import java.util.*;

class StoryParts {

    String genre;

    List<String> intro;
    List<String> middle;
    List<String> ending;

    StoryParts(String g,List<String> i,List<String> m,List<String> e){

        genre=g;
        intro=i;
        middle=m;
        ending=e;
    }
}

public class AIStoryGeneratorDSA {

    static Random rand=new Random();

    // CO1 Linear Search
    static StoryParts linearSearch(List<StoryParts> list,String genre){

        for(StoryParts s:list){

            if(s.genre.equalsIgnoreCase(genre))
            return s;
        }

        return null;
    }

    // CO1 Bubble Sort
    static void bubbleSort(List<String> arr){

        for(int i=0;i<arr.size()-1;i++){

            for(int j=0;j<arr.size()-i-1;j++){

                if(arr.get(j).compareTo(arr.get(j+1))>0){

                    String temp=arr.get(j);
                    arr.set(j,arr.get(j+1));
                    arr.set(j+1,temp);

                }
            }
        }
    }

    static int wordCount(String text){

        return text.split("\\s+").length;
    }

    static String buildStory(List<String> intro,List<String> mid,List<String> end,int size,String name){

        int target=250;

        if(size==2) target=500;
        if(size==3) target=1000;

        StringBuilder story=new StringBuilder();

        story.append(intro.get(rand.nextInt(intro.size())));

        while(wordCount(story.toString())<target-40){

            story.append(" ");
            story.append(mid.get(rand.nextInt(mid.size())));
        }

        story.append(" ");
        story.append(end.get(rand.nextInt(end.size())));

        return story.toString().replace("CHARACTER",name);
    }

    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        List<StoryParts> storyList=new ArrayList<>();


        // ADVENTURE
        storyList.add(new StoryParts(

        "Adventure",

        Arrays.asList(
        "CHARACTER always dreamed of exploring lands beyond the quiet village where life was simple but the world outside seemed full of mysteries.",
        "Since childhood CHARACTER listened to travelers who spoke about mountains, forests and hidden caves."
        ),

        Arrays.asList(
        "One morning CHARACTER packed a bag and started walking toward the deep forest.",
        "The journey was long and filled with unexpected challenges.",
        "CHARACTER crossed rivers and climbed rocky hills with determination.",
        "At night the stars reminded CHARACTER how big and mysterious the world truly was.",
        "Along the road CHARACTER met travelers who shared wisdom and survival skills."
        ),

        Arrays.asList(
        "Finally CHARACTER discovered an ancient cave filled with knowledge and wisdom left by explorers.",
        "CHARACTER returned home with courage and inspiring stories for the whole village."
        )

        ));


        // MYSTERY
        storyList.add(new StoryParts(

        "Mystery",

        Arrays.asList(
        "CHARACTER lived in an old town where strange stories and unexplained events fascinated everyone.",
        "The town library was filled with unsolved mysteries that few dared to investigate."
        ),

        Arrays.asList(
        "One evening CHARACTER noticed a strange light in an abandoned house.",
        "Curiosity pushed CHARACTER to explore the dark building.",
        "Inside the house old letters and maps revealed hidden secrets.",
        "Every clue slowly uncovered the truth behind the mysterious events.",
        "CHARACTER carefully connected each piece of evidence."
        ),

        Arrays.asList(
        "Finally the mystery was solved and the town was freed from fear.",
        "CHARACTER became known as the person who revealed the hidden truth."
        )

        ));


        // FANTASY
        storyList.add(new StoryParts(

        "Fantasy",

        Arrays.asList(
        "CHARACTER lived in a magical kingdom where dragons once ruled the skies.",
        "Ancient legends spoke about a powerful magical stone hidden in the mountains."
        ),

        Arrays.asList(
        "One day CHARACTER discovered a glowing magical crystal.",
        "The crystal guided CHARACTER through enchanted forests.",
        "Magical creatures appeared and helped during the journey.",
        "Every challenge tested courage and wisdom.",
        "CHARACTER slowly learned the true power of magic."
        ),

        Arrays.asList(
        "Finally the magical power restored peace to the kingdom.",
        "CHARACTER became the protector of the magical land."
        )

        ));


        // SCIFI
        storyList.add(new StoryParts(

        "SciFi",

        Arrays.asList(
        "CHARACTER lived in a futuristic city filled with flying vehicles and advanced robots.",
        "Scientists had recently discovered signals coming from a distant planet."
        ),

        Arrays.asList(
        "One day CHARACTER joined a mission to explore deep space.",
        "The spaceship traveled through glowing nebula clouds.",
        "Strange alien structures appeared on distant planets.",
        "Every discovery expanded human understanding of the universe.",
        "CHARACTER carefully recorded scientific observations."
        ),

        Arrays.asList(
        "After returning to Earth the discoveries changed science forever.",
        "Humanity began a new era of exploration."
        )

        ));


        // HORROR
        storyList.add(new StoryParts(

        "Horror",

        Arrays.asList(
        "CHARACTER entered a dark forest that villagers always warned about.",
        "Old stories claimed the forest was haunted."
        ),

        Arrays.asList(
        "The wind whispered through broken trees.",
        "Strange sounds echoed in the darkness.",
        "A shadow moved silently between the trees.",
        "CHARACTER felt fear but continued walking.",
        "Every step revealed something more terrifying."
        ),

        Arrays.asList(
        "Finally the truth behind the haunting was discovered.",
        "CHARACTER escaped the forest with a story nobody would forget."
        )

        ));


        // HISTORICAL
        storyList.add(new StoryParts(

        "Historical",

        Arrays.asList(
        "CHARACTER lived during the time of great kingdoms and brave warriors.",
        "History books spoke about legendary battles and heroic leaders."
        ),

        Arrays.asList(
        "CHARACTER trained hard to become a skilled warrior.",
        "Many battles tested courage and loyalty.",
        "Allies and enemies shaped the destiny of the kingdom.",
        "Every victory protected the people.",
        "Every defeat taught important lessons."
        ),

        Arrays.asList(
        "Eventually peace returned to the land.",
        "CHARACTER became part of history remembered for bravery."
        )

        ));


        Queue<String> requestQueue=new LinkedList<>();
        Stack<String> historyStack=new Stack<>();

        System.out.println("Enter Character Name:");
        String name=sc.nextLine();

        System.out.println("Genre (Adventure/Mystery/Fantasy/SciFi/Horror/Historical):");
        String genre=sc.nextLine();

        System.out.println("Story Length (1 Short / 2 Medium / 3 Long):");
        int len=sc.nextInt();

        requestQueue.add(genre);

        while(!requestQueue.isEmpty()){

            String req=requestQueue.poll();

            StoryParts s=linearSearch(storyList,req);

            if(s==null){

                System.out.println("Genre not found");
                return;
            }

            bubbleSort(s.middle);

            String story=buildStory(s.intro,s.middle,s.ending,len,name);

            historyStack.push(story);

            System.out.println("\n=========== GENERATED STORY ===========\n");
            System.out.println(story);
        }
    }
}
