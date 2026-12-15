import java.util.ArrayList;
import java.util.LinkedList;

public class HashMapFinal<K, V> {
    ArrayList<LinkedList<Entity>> list; 

    private int size = 0;
    private float lf = 0.5f; // Load factor

    public HashMapFinal(){
        list = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            list.add(new LinkedList<>());
        }
    }

    private class Entity {
        K key;
        V value;

        public Entity(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    // Put
    public void put(K key, V value){
        if((float)(size) / list.size() >= lf){
            reHash();
        }
        int hash = Math.abs(key.hashCode() % list.size());

        LinkedList<Entity> entities = list.get(hash);

        for(Entity entity : entities){
            if(entity.key.equals(key)){
                entity.value = value;
                return;
            }
        }
        
        entities.add(new Entity(key, value));

        size++;
    }

    private void reHash(){
        System.out.println("Rehashing...");
        ArrayList<LinkedList<Entity>> old = list;
        list = new ArrayList<>();

        size = 0;

        //copying
        for(int i = 0; i < old.size()*2; i++){
            list.add(new LinkedList<>());
        }

        for(LinkedList<Entity> entries : old){
            for(Entity entry : entries){
                put(entry.key, entry.value);
            }
        }
    }

    // Get
    public V get(K key){
        int hash = Math.abs(key.hashCode() % list.size());

        LinkedList<Entity> entities = list.get(hash);

        for(Entity entity : entities){
            if(entity.key.equals(key)){
                return entity.value;
            }
        }
        return null;
    }
}

// HashMap Methods:

// map.put(key, value);        // Insert or Update
// map.get(key);               // Get value
// map.containsKey(key);       // check if key exists
// map.containsValue(value);   // check if value exists
// map.remove(key);            // remove entry
// map.size();                 // number of entries
// map.isEmpty();              // check if map is empty