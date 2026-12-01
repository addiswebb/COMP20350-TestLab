void main() {
    MultiTestRunner mtr = new MultiTestRunner(new Class<?>[]{Tests.class, Tests.class});
    mtr.runTests();
}
