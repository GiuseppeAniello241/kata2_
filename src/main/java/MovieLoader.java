import java.io.IOException;
import java.net.MalformedURLException;
import java.util.List;

public interface MovieLoader {
    List<Movie> LoadAll() throws IOException;
}
