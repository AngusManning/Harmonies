package manning.angus.harmonies;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.util.Pair;
import manning.angus.harmonies.gamelogic.hexgrid.HexCoord;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.skyscreamer.jsonassert.JSONAssert;
import org.skyscreamer.jsonassert.JSONCompareMode;

import java.util.Map;

public class HexCoordTest {
    @Test
    public void testCreateAndRead(){
        HexCoord coord = new HexCoord(-3, 7);
        Assertions.assertEquals(coord.getS(), -3);
        Assertions.assertEquals(coord.getY(), 7);
    }

    @Test
    public void testWrite(){
        HexCoord coord = new HexCoord(-3, 7);
        coord.setS(17);
        coord.setY(2);
        Assertions.assertEquals(coord.getS(), 17);
        Assertions.assertEquals(coord.getY(), 2);
    }

    @Test
    public void testEquals() {
        Assertions.assertEquals(new HexCoord(78, 32), new HexCoord(78, 32));
        Assertions.assertNotEquals(new HexCoord(78, 32), new HexCoord(7878, 32));
        Assertions.assertNotEquals(new HexCoord(78, 32), new HexCoord(78, 23));
        Assertions.assertNotEquals(new HexCoord(78, 32), new HexCoord(7878, 23));
    }

    @Test
    public void testAddition() {
        HexCoord a = new HexCoord(1, 2);
        HexCoord b = new HexCoord(7, -3);
        Assertions.assertEquals(a.addTo(b), new HexCoord(8, -1));
        Assertions.assertEquals(a.addTo(b), b.addTo(a));
    }

    @Test
    public void testRotation() {
        HexCoord coord = new HexCoord(1, 0);
        Assertions.assertEquals(coord.rotate(-360), coord);
        Assertions.assertEquals(coord.rotate(-300), new HexCoord(0, 1));
        Assertions.assertEquals(coord.rotate(-240), new HexCoord(-1, 1));
        Assertions.assertEquals(coord.rotate(-180), new HexCoord(-1, 0));
        Assertions.assertEquals(coord.rotate(-120), new HexCoord(0, -1));
        Assertions.assertEquals(coord.rotate(-60), new HexCoord(1, -1));
        Assertions.assertEquals(coord.rotate(0), coord);
        Assertions.assertEquals(coord.rotate(60), new HexCoord(0, 1));
        Assertions.assertEquals(coord.rotate(120), new HexCoord(-1, 1));
        Assertions.assertEquals(coord.rotate(180), new HexCoord(-1, 0));
        Assertions.assertEquals(coord.rotate(240), new HexCoord(0, -1));
        Assertions.assertEquals(coord.rotate(300), new HexCoord(1, -1));
        Assertions.assertEquals(coord.rotate(360), coord);
    }

    @Test
    public void testSerialization() throws Exception {
        // Normal class serialisation
        HexCoord coord = new HexCoord(-3, 7);
        ObjectMapper mapper = new ObjectMapper();
        String output = mapper.writeValueAsString(coord);
        System.out.println(output);
        JSONAssert.assertEquals(output, "{\"s\":-3, \"y\":7}", JSONCompareMode.NON_EXTENSIBLE);

        // Map key serialisation
        Map<HexCoord, HexCoord> map = Map.of(new HexCoord(1, 2), new HexCoord(3, 4));
        output = mapper.writeValueAsString(map);
        System.out.println(output);
        JSONAssert.assertEquals(output, "{\"(1, 2)\":{\"s\":3, \"y\":4}}", JSONCompareMode.NON_EXTENSIBLE);
    }

    @Test
    public void testDeserialization() throws Exception {
        String json = "{\"s\":-3, \"y\":7}";
        ObjectMapper mapper = new ObjectMapper();
        Assertions.assertEquals(mapper.readValue(json, HexCoord.class), new HexCoord(-3, 7));

        json = "{\"(1, 2)\":{\"s\":3, \"y\":4}}";
        TypeReference<Map<HexCoord, HexCoord>> typeRef = new TypeReference<Map<HexCoord, HexCoord>>() {};
        Map<HexCoord, HexCoord> readValue = mapper.readValue(json, typeRef);
        Assertions.assertEquals(readValue, Map.of(new HexCoord(1, 2), new HexCoord(3, 4)));
    }
}
