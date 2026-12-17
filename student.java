public class student {
    private String name;
    private int bagSize;
    public Student(String name, int bagSize) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Invalid name");
        }

        this.name = name;
        setBagSize(bagSize);
    }
    public void setBagSize(int size) {
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException(
                "A bag must have 1-100 l"
            );
        }

        bagSize = size;
    }
    public String getName() {
        return name;
    }
    public int getBagSize() {
        return bagSize;
    }}}