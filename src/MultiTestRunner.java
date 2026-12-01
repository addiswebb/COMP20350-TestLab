public class MultiTestRunner {
    private final TestRunner[] testRunners;

    public MultiTestRunner(Class<?>[] testClasses){
        this.testRunners = new TestRunner[testClasses.length] ;

        // Instantiate a new TestRunner for every class passed into constructor
        for(int i = 0; i < testClasses.length; i++){
            this.testRunners[i] = new TestRunner(testClasses[i]);
        }
    }

    public void runTests(){
        this.runTests(false,true);
    }
    public void runTests(boolean passSilently, boolean showErrors){
        // Run each TestRunner's runTests method.
        for(TestRunner tr : this.testRunners){
            tr.runTests(passSilently, showErrors);
        }
    }
}
