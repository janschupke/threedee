package io.schupke.threedee.engine.scene;

import java.util.Map;
import java.util.HashMap;
import io.schupke.threedee.engine.graph.Mesh;

public class Scene {
    private Map<String, Mesh> meshMap;

    public Scene() {
        meshMap = new HashMap<>();
    }

    public void addMesh(String meshId, Mesh mesh) {
        meshMap.put(meshId, mesh);
    }

    public void cleanup() {
        meshMap.values().forEach(Mesh::cleanup);
    }

    public Map<String, Mesh> getMeshMap() {
        return meshMap;
    }
}
