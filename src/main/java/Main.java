import java.io.IOException;
import java.util.List;

public class Main {
    static void main() throws IOException {
        List<Movie> movies = new RemoteMovieLoader().LoadAll();
        System.out.println(movies.size());
    }
}
