/*
 * Copyright 2023 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package views.loadingAndUnloading.unloading

import models.NormalMode
import play.api.data.Form
import play.twirl.api.HtmlFormat
import views.behaviours.YesNoViewBehaviours
import views.html.loadingAndUnloading.unloading.AddUnLocodeYesNoView

class AddUnLocodeYesNoViewSpec extends YesNoViewBehaviours {

  override def applyView(form: Form[Boolean]): HtmlFormat.Appendable =
    injector.instanceOf[AddUnLocodeYesNoView].apply(form, lrn, NormalMode)(fakeRequest, messages)

  override val prefix: String = "loadingAndUnloading.unloading.addUnLocodeYesNo"

  behave.like(pageWithTitle())

  behave.like(pageWithBackLink())

  behave.like(pageWithSectionCaption("Route details - Place of unloading"))

  behave.like(pageWithHeading())

  behave.like(
    pageWithContent(
      "p",
      "The United Nations Code for Trade and Transport Locations (UN/LOCODE) is a 5-character code. It is used to identify where the goods are loaded, such as a port or clearance depot."
    )
  )

  behave.like(pageWithHint("Adding a UN/LOCODE is optional."))

  behave.like(pageWithRadioItems())

  behave.like(pageWithSubmitButton("Save and continue"))
}
