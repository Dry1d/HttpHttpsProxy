/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package HttpHttpsProxy;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.HashMap;
//import org.jsoup.Jsoup;
//import org.jsoup.nodes.Document;
//import org.jsoup.nodes.Element;
import static HttpHttpsProxy.HttpHttpsProxy.fs;
//import static HttpHttpsProxy.HttpHttpsProxy.urls;

/**
 *
 * @author Dry1d
 */
public class Download {
//
////    static Log log = HttpHttpsProxy.log;
//
//    //Т.к. сайт минъюста кривой и страничка формируется неприлично долго, требуется
//    // качать страницу через jsoup, возможно это можно сделать по другому, но пока не знаю как
//    public static boolean download_php(String url) {
//
//        urls = new HashMap<>();
//
//        try {
//            Document doc = Jsoup.connect(url)
//                    .userAgent("Chrome/4.0.249.0 Safari/532.5")
//                    .referrer("http://www.google.com")
//                    .get();
//            Element body = doc.body();
//            String[] bd = body.text().split(" ");
//            for (String b : bd) {
//                String[] urlDomain = b.split(";");
//
//                if (urlDomain.length == 2) {//для строки, длинной в 2 ячейки
//                    if (!urlDomain[1].equals("")) {
//                        if (urlDomain[1].contains(",")) {
//                            String[] splitted_domain = urlDomain[1].split(",");
//                            for (String s_domain : splitted_domain) {
//                                parseDomain(s_domain);
//                            }
//                        } else {
//                            parseDomain(urlDomain[1]);
//                        }
//                    }
//                }
//                if (urlDomain.length >= 3) {//для строки, длинной >=3 ячеек
//
////                    log.add(log,urlDomain[1]+";"+urlDomain[2]);
//                    if (!urlDomain[1].equals("")) {
//
////                        log.add(log,urlDomain[1]);
//                        if (urlDomain[1].contains(",")) {
//                            String[] splitted_domain = urlDomain[1].split(",");
//                            for (String s_domain : splitted_domain) {
//                                parseDomain(s_domain);
////                                String url_s = blockedSites.put(s_domain, s_domain);
////                                if (url_s == null) {
////                                    log.add(log,"Домен был успешно добавлен: " + s_domain);
////                                }
//
//                            }
//                        } else {
//
//                            parseDomain(urlDomain[1]);
////                            String site = blockedSites.put(urlDomain[1], urlDomain[1]);
////                            if (site == null) {
////                                log.add(log,"Домен был успешно добавлен: " + site);
////                            }
//                        }
//                    }
//                    if (!urlDomain[2].equals("")) {
//                        if (urlDomain[2].contains(",")) {
//                            String[] splitted_url = urlDomain[2].split(",");
//                            for (String s_url : splitted_url) {
//                                String url_s = urls.put(s_url, s_url);
//                                if (url_s == null) {
//                                    System.out.println("Домен был успешно добавлен: " + url_s);
//                                }
//                                //Попробуем еще воткнуть домен в blockedSites
//                                parseDomain(s_url);
//                            }
//                        } else {
//                            String url_s = urls.put(urlDomain[2], urlDomain[2]);
//                            if (url_s != null) {
//                                System.out.println("Домен был успешно добавлен: " + url_s);
//                            }
//                            parseDomain(urlDomain[2]);
//                        }
//                    }
//
//                    //Можно еще добавлять в списки IP адреса, но пока не актуально
//
//                }
////                log.add(log,urlDomain.length);
//            }
////            log.add(log,"Blocked_sites: ");
////            for (String key : blocked_sites.keySet()) {
////                    log.add(log,key);
////                }
//
//            return true;
//        } catch (IOException ex) {
//            System.out.println(ex.toString());
//            return false;
//        }
//    }
//
//    public static boolean download(File file, URL url) {
//        try (ReadableByteChannel rbc = Channels.newChannel(url.openStream()); FileOutputStream fos = new FileOutputStream(file)) {
//            fos.getChannel().transferFrom(rbc, 0, Long.MAX_VALUE);
//            return true;
////            sleep(10300);
//        } catch (Exception e) {
//            System.out.println(e.toString());
////            System.out.println("Download", e.toString());
//            return false;
//        }
//    }
//
//    public static void getblacklists() {
//        //Качаем список запрещенных сайтов с минъюста
//        //Получение текущего содержания реестра: URL: http://api.antizapret.info/all.php
//        Download.download_php("http://api.antizapret.info/all.php");
//        //Получение текущего содержания базы Минюста: URL: http://api.antizapret.info/minjust.php
//        Download.download_php("http://api.antizapret.info/minjust.php");
//
//        //Не помешает еще скачать архив https://www.shallalist.de/Downloads/shallalist.tar.gz
////                https://www.shallalist.de/Downloads/shallalist.tar.gz.md5
//        File tarbal = new File("downloads" + fs + "shallalist.tar.gz");
//        File md5 = new File("downloads" + fs + "shallalist.tar.gz.md5");
//        //Если файлы существуют, удаляем
//        if (tarbal.exists()) {
//            tarbal.delete();
//        }
//        if (md5.exists()) {
//            md5.delete();
//        }
//        //Качаем файлы архива и md5 суммы
//        try {
//            Download.download(tarbal, new URL("https://www.shallalist.de/Downloads/shallalist.tar.gz"));
//            Download.download(md5, new URL("https://www.shallalist.de/Downloads/shallalist.tar.gz.md5"));
//        } catch (MalformedURLException ex) {
//            System.out.println(ex.toString());
//        }
//        try {
//            String md5summ_file = FileSecret.getMd5Summ(tarbal.getAbsolutePath());
//            String file_md5 = FileOperations.readMd5File(md5);
//            String md5Summ_str = file_md5.substring(0, file_md5.indexOf(" "));
//            if (md5summ_file.equals(md5Summ_str)) {
//                if (file_md5.substring(file_md5.indexOf(" ") + 2, file_md5.length()).equals(tarbal.getName())) {
//                    //распаковываем
//                    Archive.untar(tarbal);
//
//                    //Потом требуется перебрать все файлы и папки и добавить домены и url к нашим спискам
//                    File tarbal_folder = new File(tarbal.getParentFile().getAbsolutePath() + fs + "tarball" + fs + "BL");
//
//                    processFilesFromFolder(tarbal_folder);
//
//                }
//            } else {
//                //Выводим ошибку
//                System.out.println("Не совпадает сумма md5");
//            }
////            System.exit(0);
//        } catch (Exception ex) {
//            System.out.println(ex.toString());
//        }
//    }
//    public static void parseDomain(String domain_url) {
//
//        domain_url = domain_url.replace("http://", "");
//
//        domain_url = domain_url.replace("https://", "");
//
////        domain_url = domain_url.replace("*.", "");
//        //Если содержит "/", значит это url
//        //Иначе это домен
//        if (domain_url.contains("/")) {
//            domain_url = domain_url.substring(0, domain_url.indexOf("/"));
//        }
//
//        String this_first_domain_level = null;
//        //Откусываем кусок домена 1-го уровня
//        for (String fdl : first_domain_levels) {
////            Запоминаем домен первого уровня
//            if (domain_url.contains(fdl)) {
//                this_first_domain_level = fdl;
//            }
//            domain_url = domain_url.replace(fdl, "");
//
//        }
////        Отрезаем все до точки, пока не останется домен второго уровня
////        Можно, конечно, через lastIndexOf, но... костылиииии и велосипееееды
//        while (domain_url.contains(".")) {
//            domain_url = domain_url.substring(domain_url.indexOf(".") + 1);
////            System.out.println(domain_url);
//        }
//
////        //Ключевая ошибка:
////        //я начал делить по точке,но это неправильно, правильно отсекать домен верхнего уровня
////        String[] splitted_domain_url = domain_url.split(".");
////
////        System.out.println(domain_url.indexOf(".")+" "+domain_url.contains(".")+" "+domain_url + " Длинна домена "+(splitted_domain_url.length - 1));
////        String first_domain_level = splitted_domain_url[splitted_domain_url.length-1];
////        String second_domain_level = splitted_domain_url[splitted_domain_url.length-2];
//        //Тут мы все соединяем и добавляем в blacklist
//        //Просто domain.com
//        String domain = domain_url + this_first_domain_level;
////        System.out.println(domain);
//        addToBL(domain);
//
//        //Домен третьего уровня
//        for (String tDL : third_domain_level) {
//            tDL = tDL + "." + domain;
//            addToBL(tDL);
//        }
//
//    }
//
//    //Непосредственная добавка домена в сам BlackList
//    private static void addToBL(String domain) {
//        System.out.println("Попытка добавить домен: " + domain + " ...");
//        String dont_added_domain = blockedSites.put(domain, domain);
//        if (dont_added_domain == null) {
//            System.out.println(domain + " Домен успешно добавлен");
//        }
//    }
//        public static void processFilesFromFolder(File tarbal_folder) {
//
//        File[] folderEntries = tarbal_folder.listFiles();
//        for (File entry : folderEntries) {
//
//            if (entry.isDirectory()) {
//                processFilesFromFolder(entry);
//                continue;
//            }
//            // иначе попался файл, обрабатываем его!
//            if (entry.getName().equals("urls")) {
//                List<String> url_list = FileOperations.readfile(entry);
//                url_list.forEach(ur -> {
//                    parseDomain(ur);
//                });
//            }
//            if (entry.getName().equals("domains")) {
//                List<String> domains_list = FileOperations.readfile(entry);
//                domains_list.forEach(domain -> {
//                    parseDomain(domain);
//                });
//            }
//        }
//    }
}
