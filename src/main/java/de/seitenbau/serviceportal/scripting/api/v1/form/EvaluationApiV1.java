package de.seitenbau.serviceportal.scripting.api.v1.form;

import java.util.List;
import java.util.Map;

/**
 * Bewertet externe Sichtbarkeitsbedingungen.
 * <p>
 * Implementierungen werden von der Scripting-API bereitgestellt. Script-Autoren müssen diese
 * Schnittstelle nicht verwenden; sie rufen weiterhin {@link FormV1#getContent()} auf.
 */
@FunctionalInterface
public interface EvaluationApiV1
{
  /**
   * Wertet eine externe Sichtbarkeitsbedingung aus.
   *
   * @param formElementKey Key des Feldes oder der Gruppeninstanz, an der die Bedingung hängt
   * @param conditionIndexPath Pfad zur Bedingung innerhalb des Formularelements
   * @param fieldValues aktuelle Feldwerte des Formulars
   * @param language Sprache des Formulars
   *
   * @return {@code true}, wenn die Bedingung erfüllt ist, sonst {@code false}
   */
  boolean evaluateExternalDisplayCondition(
      String formElementKey,
      List<Integer> conditionIndexPath,
      Map<FormFieldKeyV1, Object> fieldValues,
      String language);
}
