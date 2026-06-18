package HttpHttpsProxy;

import java.io.File;

import static HttpHttpsProxy.HttpHttpsProxy.cache;

public class CacheOperations {
        /**
     * Looks for File in cache
     *
     * @param url of requested file
     * @return File if file is cached, null otherwise
     */
    public static File getCachedPage(String url) {
        return cache.get(url);
    }

    /**
     * Adds a new page to the cache
     *
     * @param urlString URL of webpage to cache
     * @param fileToCache File Object pointing to File put in cache
     */
    public static void addCachedPage(String urlString, File fileToCache) {
        cache.put(urlString, fileToCache);
    }

//    static boolean dontCached(String urlStr) {
//        if (dontCache.get(urlStr) != null) {
//            System.out.println(dontCache.get(urlStr));
//            return true;
//        }
//        return false;
//    }
}
