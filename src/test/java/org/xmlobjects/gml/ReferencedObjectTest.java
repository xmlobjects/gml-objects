/*
 * SPDX-License-Identifier: Apache-2.0
 * Copyright Claus Nagel <claus.nagel@gmail.com>
 */

package org.xmlobjects.gml;

import org.junit.jupiter.api.Test;
import org.xmlobjects.gml.model.geometry.primitives.Point;
import org.xmlobjects.gml.model.geometry.primitives.PointProperty;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class ReferencedObjectTest {

    @Test
    void updatesReferenceOnlyIfRequested() {
        Point point = new Point();
        point.setId("id");

        PointProperty property = new PointProperty();
        property.setHref("other.gml#id");
        property.setReferencedObjectIfValid(point, false);
        assertSame(point, property.getObject());
        assertEquals("other.gml#id", property.getHref());

        property.setReferencedObjectIfValid(point);
        assertEquals("#id", property.getHref());
    }
}
