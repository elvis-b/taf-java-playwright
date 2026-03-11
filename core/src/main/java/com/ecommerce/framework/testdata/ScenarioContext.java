package com.ecommerce.framework.testdata;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Simple key/value store for sharing data between step definitions within a single scenario.
 * Scoped to "cucumber-glue" so Spring creates one instance per scenario and cleans it up
 * automatically — no manual clearing needed in most cases.
 * <p>
 * Inject with {@code @Autowired} in any step class, then use set/get to pass data around:
 * {@code scenarioContext.set("createdProduct", product);}
 * {@code Product p = scenarioContext.get("createdProduct", Product.class);}
 */
@Component
@Scope("cucumber-glue")
public class ScenarioContext {

    private final Map<String, Object> store = new HashMap<>();

    /** Store any value under the given key, overwriting any previous value. */
    public void set(String key, Object value) {
        store.put(key, value);
    }

    /**
     * Retrieve a stored value cast to the given type.
     * Throws IllegalStateException if the key doesn't exist.
     */
    public <T> T get(String key, Class<T> type) {
        if (!store.containsKey(key)) {
            throw new IllegalStateException(
                    "ScenarioContext: no value stored for key '" + key + "'. "
                    + "Available keys: " + store.keySet());
        }
        return type.cast(store.get(key));
    }

    /** Returns {@code true} if the given key has been stored. */
    public boolean has(String key) {
        return store.containsKey(key);
    }

    /**
     * Explicitly clears all entries. Not usually needed with cucumber-glue scope,
     * but safe to call from an @After hook as an extra safeguard.
     */
    public void clear() {
        store.clear();
    }
}
