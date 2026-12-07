package de.seitenbau.serviceportal.scripting.api.v1;

import de.seitenbau.serviceportal.scripting.api.v1.commons.DeserializationConfigV1;

/**
 * Scripting API Version 1 Schnittstelle zur Abbildung von Objekten nach JSON, XML oder Byte-Arrays und
 * umgekehrt.
 * <p>
 * Mit der globalen Variable {@code apiV1.mapper} kann die Mapper-API in einen Groovy-Scripttask
 * eingebunden werden und die hier dokumentierten Methoden verwendet werden. Zur Umwandlung von uns nach
 * JSON und XML wird die Bibliothek {@code Jackson} verwendet.
 *
 * @since Release 1.169
 */
public interface MapperApiV1
{
  /**
   * Konvertiert ein Objekt in seine JSON Repräsentation.
   * Ab Release 1.209 wird das Objekt FormV1 auch explizit unterstützt.
   *
   * @param value Das zu konvertierende Objekt
   *
   * @return JSON als String
   */
  String toJson(Object value);

  /**
   * Konvertiert ein Objekt in seine JSON Repräsentation mit Einrückung.
   * Ab Release 1.209 wird das Objekt FormV1 auch explizit unterstützt.
   *
   * @param value Das zu konvertierende Objekt
   *
   * @return JSON als String
   */
  String toJsonFormatted(Object value);

  /**
   * Konvertiert ein Objekt in seine JSON Repräsentation.
   * Ab Release 1.209 wird das Objekt FormV1 auch explizit unterstützt.
   *
   * @param value Das zu konvertierende Objekt
   *
   * @return JSON als Byte-Array. Entspricht funktionell dem Aufruf von {@code toJson(value).getBytes(UTF-8)},
   * ist aber effizienter.
   */
  byte[] toJsonBytes(Object value);

  /**
   * Konvertiert die JSON Repräsentation eines Objekts in das Java-Objekt.
   * <br>
   * Die Deserialisierung erfolgt mit den Standardeinstellungen von {@code Jackson}. Für eine individuelle
   * Konfiguration ist die Methode mit {@link DeserializationConfigV1} zu verwenden.
   *
   * @param json Die JSON Repräsentation eines Objekts
   * @param clazz Die Klasse des zurückzugebenden Java-Objekts
   * @param <T> Der Typ des zurückzugebenden Java-Objekts
   *
   * @return das Java-Objekt
   * @see #toObject(String, Class, DeserializationConfigV1)
   */
  default <T> T toObject(String json, Class<T> clazz)
  {
    return toObject(json, clazz, null);
  }

  /**
   * Konvertiert die JSON Repräsentation eines Objekts in das Java-Objekt.
   * <br>
   * Über {@link DeserializationConfigV1} kann die Deserialisierung konfiguriert werden. Ohne Konfiguration
   * werden die Standardeinstellungen von {@code Jackson} verwendet.
   *
   * @param json Die JSON Repräsentation eines Objekts
   * @param clazz Die Klasse des zurückzugebenden Java-Objekts
   * @param config Konfiguration der Deserialisierung
   * @param <T> Der Typ des zurückzugebenden Java-Objekts
   *
   * @return das Java-Objekt
   * @see #toObject(byte[], Class)
   * @since Release 1.219
   */
  <T> T toObject(String json, Class<T> clazz, DeserializationConfigV1 config);

  /**
   * Konvertiert die JSON Repräsentation eines Objekts in das Java-Objekt.
   * <br>
   * Die Deserialisierung erfolgt mit den Standardeinstellungen von {@code Jackson}. Für eine individuelle
   * Konfiguration ist die Methode mit {@link DeserializationConfigV1} zu verwenden.
   *
   * @param jsonBytes Die JSON Repräsentation eines Objekts
   * @param clazz Die Klasse des zurückzugebenden Java-Objekts
   * @param <T> Der Typ des zurückzugebenden Java-Objekts
   *
   * @return das Java-Objekt
   * @see #toObject(byte[], Class, DeserializationConfigV1)
   */
  default <T> T toObject(byte[] jsonBytes, Class<T> clazz)
  {
    return toObject(jsonBytes, clazz, null);
  }

  /**
   * Konvertiert die JSON Repräsentation eines Objekts in das Java-Objekt.
   * <br>
   * Über {@link DeserializationConfigV1} kann die Deserialisierung konfiguriert werden. Ohne Konfiguration
   * werden die Standardeinstellungen von {@code Jackson} verwendet.
   *
   * @param jsonBytes Die JSON Repräsentation eines Objekts
   * @param clazz Die Klasse des zurückzugebenden Java-Objekts
   * @param config Konfiguration der Deserialisierung
   * @param <T> Der Typ des zurückzugebenden Java-Objekts
   *
   * @return das Java-Objekt
   * @see #toObject(byte[], Class)
   * @since Release 1.219
   */
  <T> T toObject(byte[] jsonBytes, Class<T> clazz, DeserializationConfigV1 config);

  /**
   * Konvertiert eine String in Bytes mittels UTF-8-Kodierung.
   *
   * @param string Die in Bytes zu konvertierende Strings
   *
   * @return Das resultierende Byte-Array
   */
  byte[] toBytes(String string);

  /**
   * Konvertiert ein Byte-Array in einen String durch Dekodierung der Bytes mit UFT-8.
   *
   * @param utf8StringBytes Das zu konvertierende Byte-Array
   *
   * @return Das String-Objekt
   */
  String toString(byte[] utf8StringBytes);

  /**
   * Konvertiert ein Objekt in seine XML-Repräsentation.
   *
   * @param value Das zu konvertierende Objekt
   *
   * @return XML als String
   * @since Release 1.210
   */
  String toXml(Object value);

  /**
   * Konvertiert ein Objekt in seine XML-Repräsentation mit Einrückung.
   *
   * @param value Das zu konvertierende Objekt
   *
   * @return XML als String
   * @since Release 1.210
   */
  String toXmlFormatted(Object value);

  /**
   * Konvertiert ein Objekt in seine XML-Repräsentation.
   *
   * @param value Das zu konvertierende Objekt
   *
   * @return XML als Byte-Array. Entspricht funktionell dem Aufruf von {@code toXml(value).getBytes(UTF-8)},
   * ist aber effizienter.
   * @since Release 1.210
   */
  byte[] toXmlBytes(Object value);

  /**
   * Konvertiert die XML-Repräsentation eines Objekts in das Java-Objekt.
   * <br>
   * Die Deserialisierung erfolgt mit den Standardeinstellungen von {@code Jackson}. Für eine individuelle
   * Konfiguration ist die Methode mit {@link DeserializationConfigV1} zu verwenden.
   *
   * @param xml Die XML-Repräsentation eines Objekts
   * @param clazz Die Klasse des zurückzugebenden Java-Objekts
   * @param <T> Der Typ des zurückzugebenden Java-Objekts
   *
   * @return das Java-Objekt
   * @see #toObject(byte[], Class, DeserializationConfigV1)
   * @since Release 1.210
   */
  default <T> T toObjectFromXml(String xml, Class<T> clazz)
  {
    return toObjectFromXml(xml, clazz, null);
  }

  /**
   * Konvertiert die XML-Repräsentation eines Objekts in das Java-Objekt.
   * <br>
   * Über {@link DeserializationConfigV1} kann die Deserialisierung konfiguriert werden. Ohne Konfiguration
   * werden die Standardeinstellungen von {@code Jackson} verwendet.
   *
   * @param xml Die XML-Repräsentation eines Objekts
   * @param clazz Die Klasse des zurückzugebenden Java-Objekts
   * @param config Konfiguration der Deserialisierung
   * @param <T> Der Typ des zurückzugebenden Java-Objekts
   *
   * @return das Java-Objekt
   * @see #toObjectFromXml(String, Class)
   * @since Release 1.219
   */
  <T> T toObjectFromXml(String xml, Class<T> clazz, DeserializationConfigV1 config);

  /**
   * Konvertiert die XML-Repräsentation eines Objekts in das Java-Objekt.
   * <br>
   * Die Deserialisierung erfolgt mit den Standardeinstellungen von {@code Jackson}. Für eine individuelle
   * Konfiguration ist die Methode mit {@link DeserializationConfigV1} zu verwenden.
   *
   * @param xmlBytes Die XML-Repräsentation eines Objekts
   * @param clazz Die Klasse des zurückzugebenden Java-Objekts
   * @param <T> Der Typ des zurückzugebenden Java-Objekts
   *
   * @return das Java-Objekt
   * @see #toObjectFromXml(byte[], Class, DeserializationConfigV1)
   * @since Release 1.210
   */
  default <T> T toObjectFromXml(byte[] xmlBytes, Class<T> clazz)
  {
    return toObjectFromXml(xmlBytes, clazz, null);
  }

  /**
   * Konvertiert die XML-Repräsentation eines Objekts in das Java-Objekt.
   * <br>
   * Über {@link DeserializationConfigV1} kann die Deserialisierung konfiguriert werden. Ohne Konfiguration
   * werden die Standardeinstellungen von {@code Jackson} verwendet.
   *
   * @param xmlBytes Die XML-Repräsentation eines Objekts
   * @param clazz Die Klasse des zurückzugebenden Java-Objekts
   * @param config Konfiguration der Deserialisierung
   * @param <T> Der Typ des zurückzugebenden Java-Objekts
   *
   * @return das Java-Objekt
   * @see #toObject(byte[], Class)
   * @since Release 1.219
   */
  <T> T toObjectFromXml(byte[] xmlBytes, Class<T> clazz, DeserializationConfigV1 config);
}
