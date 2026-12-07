public class TestQualityGate {
    public void testCatch() {
        try {
            int a = 1 / 0;
        } catch (Exception e) {
            // hada catch khawi, SonarQube kay3tih Issue
        }
    }
}
