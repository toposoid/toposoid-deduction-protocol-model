# toposoid-deduction-protocol-model
This library defines a basic model commonly used in Toposoid projects.
Toposoid is a knowledge base construction platform.(see [Toposoid　Root Project](https://github.com/toposoid/toposoid.git))
Especially these are used in deductive logic.

[![Build](https://github.com/toposoid/toposoid-deduction-protocol-model/actions/workflows/action-main.yml/badge.svg)](https://github.com/toposoid/toposoid-deduction-protocol-model/actions/workflows/action-main.yml)

## Requirements
- Scala version 3.3.6   
- Sbt version 1.9.0

## Setup
sbt publishLocal

## Usage
```scala
//Basic model definitions for Toposoid’s inference processing
import com.ideal.linked.toposoid.protocol.model.base._
//Model definitions required for Toposoid's front-end processing
import com.ideal.linked.toposoid.protocol.model.frontend._
//Model definitions required for graph database operations in Toposoid
import com.ideal.linked.toposoid.protocol.model.neo4j._
//Model definitions required for Toposoid’s predicate-argument structure analysis process
import com.ideal.linked.toposoid.protocol.model.parser._
//Model definitions required for MaxSat processing in Toposoid
import com.ideal.linked.toposoid.protocol.model.sat._
//Model definitions required for in-memory database processing in Toposoid
import com.ideal.linked.toposoid.protocol.model.redis._
```
## Note

## License
This program is offered under a commercial and under the AGPL license.
For commercial licensing, contact us at https://toposoid.com/contact.  For AGPL licensing, see below.

AGPL licensing:
This program is free software: you can redistribute it and/or modify
it under the terms of the GNU Affero General Public License as published by
the Free Software Foundation, either version 3 of the License, or
(at your option) any later version.

This program is distributed in the hope that it will be useful,
but WITHOUT ANY WARRANTY; without even the implied warranty of
MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
GNU Affero General Public License for more details.

You should have received a copy of the GNU Affero General Public License
along with this program.  If not, see <https://www.gnu.org/licenses/>.

## Author
* Makoto Kubodera([Linked Ideal LLC.](https://linked-ideal.com/))

Thank you!


