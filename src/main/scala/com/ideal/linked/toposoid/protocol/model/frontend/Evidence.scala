/*
 * Copyright (C) 2025  Linked Ideal LLC.[https://linked-ideal.com/]
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as
 * published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */

package com.ideal.linked.toposoid.protocol.model.frontend

import play.api.libs.json.OWrites
import play.api.libs.json.Reads
import play.api.libs.json.Json

case class Evidence(documentId:String, filename:String, sentences:List[String], images:List[String]=List.empty[String], tables:List[String]=List.empty[String])
object Evidence {
  implicit val jsonWrites:OWrites[Evidence] = Json.writes[Evidence]
  implicit val jsonReads:Reads[Evidence] = Json.reads[Evidence]
}