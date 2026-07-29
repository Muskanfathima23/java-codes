import java.io.File;
class Main {
    public static void main(String[] args){
            File folder=new File("students");

            if(folder.mkdir()){
                System.out.println("Folder created ");
            }
            else{
                System.out.println("folder no ");
            }
        }
    }
    