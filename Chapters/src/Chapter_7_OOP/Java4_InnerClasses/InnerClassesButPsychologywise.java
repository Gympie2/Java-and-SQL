package Chapter_7_OOP.Java4_InnerClasses;

class CognitiveSubClasses {

    String cognitivitySubject = "\nSome subtopics of Cognitive Psychology: \n";

    class SubTopicMemory {
        String memory = "The first subject relating to cognitive psychology is memory";
    }

    //inner classes can also be static, not requiring you to create an object of the outer class anymore
    static class SubTopicBiases {
        String biases = "The second subject consists of biases";
    }

    //inner classes can also be made private or protected, but I chose not to do that in the exercise
    class SubTopicDecisionMaking {
        String decisionMaking = "And lastly, the third chosen subject relating to cognitive psychology is decision making";
    }
}

public class InnerClassesButPsychologywise {
    public static void main(String[] args) {
        CognitiveSubClasses cognitiveSubTopics = new CognitiveSubClasses();

        CognitiveSubClasses.SubTopicMemory myFirstSubTopic = cognitiveSubTopics.new SubTopicMemory();
        CognitiveSubClasses.SubTopicBiases mySecondSubTopic = new CognitiveSubClasses.SubTopicBiases(); //static inner class, you can see that I didn't call upon the outer class object
        CognitiveSubClasses.SubTopicDecisionMaking myThirdSubTopic = cognitiveSubTopics.new SubTopicDecisionMaking();

        System.out.println(cognitiveSubTopics.cognitivitySubject);
        System.out.println(myFirstSubTopic.memory);
        System.out.println(mySecondSubTopic.biases);
        System.out.println(myThirdSubTopic.decisionMaking);
    }
}

//Inner classes can also access values and methods from the outer class. I did not put that to use in this exercise, but I might just try it in the future