package fixcode;

public class NestedSwitch {

    public String getSelection(int category, int choice) {
        String result = "";

        switch (category) {
            case 1: // Drink category
                switch (choice) {
                    case 1:
                        result = category + ", You selected: Tea";
                        break;
                    case 2:
                        result = category + ", You selected: Coffee";
                        break;
                    case 3:
                        result = category + ", You selected: Juice";
                        break;
                    default:
                        result = category + ", Invalid drink choice";
                        break;
                }
                break;

            case 2: // Food category
                switch (choice) {
                    case 1:
                        result = category + ", You selected: Pizza";
                        break;
                    case 2:
                        result = category + ", You selected: Burger";
                        break;
                    case 3:
                        result = category + ", You selected: Sandwich";
                        break;
                    default:
                        result = category + ", Invalid food choice";
                        break;
                }
                break;

            default:
                result = category + ", Invalid category";
                break;
        }

        return result;
    }
}
