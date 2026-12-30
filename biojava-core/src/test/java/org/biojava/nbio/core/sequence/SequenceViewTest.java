/*
 *                    BioJava development code
 *
 * This code may be freely distributed and modified under the
 * terms of the GNU Lesser General Public Licence.  This should
 * be distributed with the code.  If you do not have a copy,
 * see:
 *
 *      http://www.gnu.org/copyleft/lesser.html
 *
 * Copyright for this code is held jointly by the individual
 * authors.  These should be listed in @author doc comments.
 *
 * For more information on the BioJava project and its aims,
 * or to join the biojava-l mailing list, visit the home page
 * at:
 *
 *      http://www.biojava.org/
 *
 */
package org.biojava.nbio.core.sequence;

import org.biojava.nbio.core.exceptions.CompoundNotFoundException;
import org.biojava.nbio.core.sequence.compound.AminoAcidCompound;
import org.biojava.nbio.core.sequence.compound.AminoAcidCompoundSet;
import org.biojava.nbio.core.sequence.compound.NucleotideCompound;
import org.biojava.nbio.core.sequence.template.CompoundSet;
import org.biojava.nbio.core.sequence.template.SequenceView;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class SequenceViewTest {

	@Test
	public void testGetCompoundAt() throws CompoundNotFoundException {
		SequenceView<NucleotideCompound> s = new DNASequence("ATGC").getSubSequence(1, 4);
		assertEquals("Compound @ 1", s.getCompoundAt(1).toString(), "A");
		assertEquals("Compound @ 3", s.getCompoundAt(3).toString(), "G");
		assertEquals("Compound @ 3", s.getSubSequence(2,3).getCompoundAt(1).toString(), "T");
	}

	@Test
	public void testSingleAminoAcidCount() throws CompoundNotFoundException {
		SequenceView<AminoAcidCompound> s = new ProteinSequence("GAAG").getSubSequence(2, 3);
		AminoAcidCompoundSet cs = new AminoAcidCompoundSet();
		AminoAcidCompound a = cs.getCompoundForString("A");
		// Same long name as A, but a different key in the composition map.
		AminoAcidCompound other = new AminoAcidCompound(cs, "?", "Ala", "Other", null);

		assertEquals(2, s.countCompounds(a));
		assertEquals(0, s.countCompounds(other));
	}

	@Test
	public void testCountCompounds() throws CompoundNotFoundException {
		SequenceView<NucleotideCompound> s = new DNASequence("TAAGCT").getSubSequence(2, 5);
		CompoundSet<NucleotideCompound> cs = s.getCompoundSet();
		NucleotideCompound a = cs.getCompoundForString("A");
		NucleotideCompound g = cs.getCompoundForString("G");
		NucleotideCompound t = cs.getCompoundForString("T");

		assertEquals(0, s.countCompounds());
		assertEquals(2, s.countCompounds(a));
		assertEquals(0, s.countCompounds(t));
		assertEquals(4, s.countCompounds(a, a));
		assertEquals(5, s.countCompounds(a, g, a, t));
		assertEquals(7, s.countCompounds(a, g, a, t, a));
	}

	@Test
	public void testLastIndexOf() throws CompoundNotFoundException {
		SequenceView<NucleotideCompound> s = new DNASequence("ATGC").getSubSequence(1, 4);
		CompoundSet<NucleotideCompound> cs = s.getCompoundSet();
		assertEquals("Last index of ", 4, s.getLastIndexOf(cs.getCompoundForString("C")));

		s = new DNASequence("GAAAAAAAAG").getSubSequence(1, 10);
		assertEquals("Last index of G is 10", 10,
				s.getLastIndexOf(cs.getCompoundForString("G")));
		assertEquals("Last index of G is 5", 6,
				s.getSubSequence(5, 10).getLastIndexOf(cs.getCompoundForString("G")));
	}

	@Test
	public void testInverse() throws CompoundNotFoundException {
		SequenceView<NucleotideCompound> s = new DNASequence("ATGC").getSubSequence(2, 3).getInverse();
		assertEquals("Reversed complementing view", s.getSequenceAsString(), "CA");
	}
}
