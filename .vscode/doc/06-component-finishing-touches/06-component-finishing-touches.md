# Portfolio Part 6: Finishing Touches

- **Name**: Hedya Sangam
- **Dot Number**: sangam.4
- **Due Date**: 12/9/2026 11:59 pm

## Assignment Overview

By now, you should have an entire component implemented at all levels. For
example, you should have two interfaces, an abstract class, and a kernel
implementation.

Now, we want you to start producing your actual portfolio. To do that, you
need to do a few things first:

1. **You need to add testing**: tests can be written basically as soon as you
   have designed your interfaces. Of course, because of how many changes your
   design has probably had up to this point, writing tests that early may lead
   to a lot of rework. Therefore, there is no better time to start testing than
   now that you have something more concrete.
2. **You need to share some use cases**: while having an API is useful, it's
   not always clear how and why someone would use it. Therefore, you should
   probably replicate some of the proof-of-concept work you did previously
   using your complete component.
3. **You need to publish your work**: if you haven't yet already, now would
   be a good time to publish your component to a public repo like GitHub.

These are the three main tasks we want you to complete to round out your
portfolio project. However, there are tons of ways to take your work to the next
level, such as:

1. **Publish your documentation**: one of the perks of using JUnit is that you
   can directly convert all those comments you made in your code to HTML
   files that can be hosted as Java documentation. How do you think the OSU
   API works?
2. **Start a CI pipeline**: it's very likely that you won't touch your component
   again after this class. That said, maybe you want to actual publish your
   component to a dependency manager like Maven. If so, it's a good idea to
   setup some automated testing and deployment through "Continuous Integration."
   GitHub Actions is a common tool for this, so why not look into it?
3. **Track version history**: in the world of software development, it's very
   important that you version your API with a version number. There are many
   different techniques for versioning software, but a date-based system is
   pretty easy. If you release your component on a particular date, use that
   date as the version number. Alternatively, you can make use of other
   techniques like semantic versioning.

Many of these additional techniques are somewhat out of the scope of this
course, but just knowing about them could set you up for long term success.

## Assignment Checklist



To be sure you have completed everything on this assignment, we have littered
this document with TODO comments. You can browse all of them in VSCode by
opening the TODOs window from the sidebar. The icon looks like a tree and will
likely have a large number next to it indicating the number of TODOS. You'll
chip away at that number over the course of the semester. However, if you'd
like to remove this number, you can disable it by removing the following
line from the `settings.json` file:

```json
"todo-tree.general.showActivityBarBadge": true,
```

Which is not to be confused with the following setting that adds the counts
to the tree diagram (you may remove this one as well):

```json
"todo-tree.tree.showCountsInTree": true,
```

## Assignment Learning Objectives

Without learning objectives, there really is no clear reason why a particular
assessment or activity exists. Therefore, to be completely transparent, here is
what we're hoping you will learn through this particular aspect of the portfolio
project. Specifically, students should be able to:

1. Design a test plan for a software sequence component
2. Provide example use cases of a software sequence component
3. Use version control software to share a repository of code
4. Reflect on the software development process and the individual's own growth

## Assignment Rubric

Unlike previous parts of the portfolio project, in this part of the project,
you'll receive a summative assessment, which usually involves a more critical
lens. In other words, at this stage, we're expecting you to demonstrate some
mastery of the material. See the rubric items for specifics.

| Learning Objective                                                                              | Subcategory              | Weight | Missing                                                               | Beginning                                                                                                                                          | Developing                                                                                                               | Meeting                                                                                                                                                                                                                                                                                         |
| ----------------------------------------------------------------------------------------------- | ------------------------ | ------ | --------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Students should be able to design a JUnit test plan that thoroughly tests all component methods | Procedural Creation      | 15     | (0) No attempt is made to test the component                          | (5) Minimal testing is provided that only covers a small portion of the codebase                                                                   | (10) A test suite is designed but misses some key test cases                                                             | (15) A thorough test plan is designed that covers the entire codebase                                                                                                                                                                                                                           |
| Students should be able to generate two qualitatively different use cases of their component    | Factual Creation         | 10     | (0) No attempt is made to generate two use cases of the component     | (3) At least one use case is provided                                                                                                              | (7) Two use cases are provided but are not significantly different from each other                                       | (10) Two qualitatively different uses cases are provided showcasing the range of possible uses for the component                                                                                                                                                                                |
| Students should be able to reflect on the software development process                          | Metacognitive Evaluation | 15     | (0) No attempt is made to reflect on the software development process | (5) A low effort reflection is made to answer the questions and/or clearly falls from a tool like ChatGPT                                          | (10) A genuine reflection is made but some answers are thin or missing                                                   | (15) A genuine reflection is provided that shows metacognition (i.e., a deep consideration for how you've changed or developed)                                                                                                                                                                 |
| Students should be able to judge the polish of their component                                  | Procedural Evaluation    | 10     | (0) No attempt is made to polish up the component                     | (3) The overall level of polish is consistent with expectations from previous assignments, but no further effort is made to show pride in the work | (7) Polish is demonstrated through adherence to the OSU discipline only; no personal discipline or style is demonstrated | (10) Component demonstrates a high level of pride in the work by not only adhering to the OSU discipline but also by adopting a personal style, which can be demonstrated by documenting the use cases and testing, updating the main README, curating the GitHub page layout for readers, etc. |

Below is further rationale/explanation for the rubric items above:

1. All component methods must be tested including the Standard,
   kernel, and secondary methods. The format of testing will be different from
   the style used in the course because it is unlikely that you will have an
   existing component to test against (more on this below).
2. There must be at least two different sample codes provided that
   show how the component might be used. For example, consider how `XMLTree`
   was used to create the `RSSReader` and the `RSSAggregator`. There is no
   expectation that you provide samples to this much depth, but two files
   with at least a main method would be excellent.
3. As you work through these finishing touches, take a moment to
   reflect on the software development process. There are reflection prompts
   below. You should also reflect on your growth as a developer and share
   details about what you've learned.
4. The overall component must exhibit a high level of polish.
   Because all previous parts of this assignment are meant to be formative,
   assessments were generally charitable. In this phase, you should submit
   a component as if you were a professional software engineer. Follow good
   practices like using good variable names, documenting your methods, and
   overall adhering to the discipline.

## Pre-Assignment Tasks

To finish your component, make a branch off of main in your new repo called
something like `finishing-touches`. There are many ways to do this, but my
preference is to use GitHub Desktop. From there, you can click the `Branch`
tab, select `New branch`, and name your new branch. Alternatively, VSCode has
its own GUI for git. You can also make use of the command line directly in
VSCode to run git commands. It's entirely up to you. Regardless of your choice,
we'll want a branch that you can later make a pull request from with all
your changes.

**Note**: because you may have changes still sitting in a pull request,
you'll want to make this new branch directly from main. This may seem weird
because you won't be able to see the other parts (e.g., your proof of concept)
in VSCode. This is okay as parts 1-5 can be executed in isolation and merged
together later. However, this does mean that you may be waiting for a pull
request to see if your different features fit together. Once the pull request
merges, you will need to pull the changes from main into your current branch
to see them. If you don't like this workflow, you may try following the
rebase strategies described [here](https://stackoverflow.com/questions/35790561/working-while-waiting-for-pending-pr)
and [here](https://stackoverflow.com/questions/18021888/continue-working-on-a-git-branch-after-making-a-pull-request).



## Assignment Tasks

Your primary task for this assignment is to polish up your code and get it
ready to publish. To do that, you are being tasked with testing all of your
existing code. You are also being tasked with coming up with at least two
samples of your component being used for something. When all is said and done,
you will publish your component to an open-source repository of your choosing.

### Testing

As a part of testing your code, you will need to create a couple test files
in the `test` directory. One of the files will be the JUnit test file for the
kernel. Meanwhile, the other file will be the JUnit test file for the abstract
class.

Unlike throughout the semester, testing will not involve testing against
a reference implementation. As a result, testing is a bit messier and will
involve calling kernel methods to check state. For example, here is a test
case for one of the getters in NaturalNumber:

```java
@Test
public void testIsZero() {
    NaturalNumber n = new NaturalNumber1L();
    assertEquals(true, n.isZero());
}
```

Note that this kind of testing is not as effective as the reference testing
because it doesn't verify the entirety of the number's state. For example,
it's possible that `n.isZero()` somehow changes the state of `n`. By only
verifying the boolean value, there's no way of knowing if the remaining
number is still intact. Therefore, it's probably better to write a test
as follows:

```java
@Test
public void testGetXOne() {
    NaturalNumber n = new NaturalNumber1L();
    NaturalNumber nCopy = new NaturalNumber1L();
    assertEquals(true, n.isZero());
    assertEquals(nCopy, n);
}
```

At least that way, you know the number is unchanged (i.e., `isZero()` properly
restored `n`).

### Use Cases

Another requirement to finish the project is to provide a couple of use cases
for your component. To do that, the only expectation is that you generate
two Java files in `src` with example code using your component either as part of
the representation of some other proof-of-concept component or directly in
`main`. For instance, the following class would be a extremely minimal example
of how NaturalNumber might be used as part of a representation:

```java
public class WholeNumber {

    private NaturalNumber n;

    public WholeNumber(int n) {
       assert n >= 0 : "Violation of: n >= 0";
       this.n = new NaturalNumber1L(n);
    }

    public void countUp() {
       this.n.increment();
    }
}
```

### Polish

Overall polish involves a variety of efforts to demonstrate code quality.
One of which would be directory structure. As an example, I would recommend
that your directories look as follows before submission:

```text
│   .gitattributes
│   .gitignore
│   LICENSE
│   README.md
│
├───.vscode
│       extensions.json
│       osu-cse-checkstyle-config.xml
│       osu-cse-formatter.xml
│       settings.json
│
├───doc
│   │   README.md
│   │
│   ├───01-component-brainstorming
│   │       01-component-brainstorming.md
│   │
│   ├───02-component-proof-of-concept
│   │       02-component-proof-of-concept.md
│   │
│   ├───03-component-interfaces
│   │       03-component-interfaces.md
│   │
│   ├───04-component-abstract-class
│   │       04-component-abstract-classes.md
│   │
│   ├───05-component-kernel-implementation
│   │       05-component-kernel-implementation.md
│   │
│   └───06-component-finishing-touches
│           06-component-finishing-touches.md
│
├───lib
│       components.jar
│       hamcrest-core-1.3.jar
│       junit-4.13.2.jar
│       README.md
│
├───src
│   │   NaturalNumberDemo.java
│   │   README.md
│   │   WholeNumber.java
│   │
│   └───components
│       └───naturalnumber
│                       NaturalNumber.java
│                       NaturalNumber1L.java
│                       NaturalNumberKernel.java
│                       NaturalNumberSecondary.java
│
└───test
    │   README.md
    │
    └───components
        └───naturalnumber
                        NaturalNumber1LTest.java
                        NaturalNumberTest.java
```

In addition, you'll want to take into account everything you've learned over
the last two semesters to ensure your code is of good quality. That includes
but is not limited to documenting your methods with parameter modes, giving your
variables good names, making good use of whitespace, respecting CheckStyle, and
just generally not taking shortcuts. Ultimately, you should be incorporating
the feedback you've received throughout this process into your final product.
**Have some pride in your work!**

## Post-Assignment Tasks

The following sections detail everything that you should do once you've
completed the assignment.

### Reflection

Now that you have created a software component from scratch, it's time to
reflect on that process as well as take some time to think about your
growth as a developer. Below, you will find a series of reflection prompts.
Take some time to fill them out honestly.

> A common gripe that students express is how much they feel the work they do
> in class fails to map to the real world. Now that you've had a chance to
> complete the portfolio project, how much better (or worse) do you think you
> understand software development and why?

Answer:

This project really helped me fully understand software development, what goes into it, and how each part is connected and built off of something else. Designing the kernel methods and building a custom class and building it from the ground up really helped me see the connections between each part, and now I feel like I have a better understanding of how both software methods and artifical neurons work, and I could do this again with another idea if I wanted to. I think that testing without an answer key is also important to know how to do because it is important to go through all of the possible scenarios when building something that goes into the real world. Using GitHub and spesific actions like pulling/pushing, having a change log, etc., also helped me better understand how everything will most likely be organized in a professional environment.

> Also, did the portfolio project surface any gaps in your own knowledge of
> software development. If so, what are those gaps and how did you address them?

Answer:

Some gaps that I saw within my own work/thinkig include operator order: hash = hash + a ^ b runs as (hash + a) ^ b; I noticed and fixed it with +=. I also had to pay a lot of attention to all the brackets I was using and where I was writing in the code to make sure that the action would be done when it really should be and not too early/too late. I also learned about how the import says where a class lives, and not where the file goes. I also misjudged where some of the methods would originally go- kernel vs. secondary- so I had to go back and rethink that a little bit. Another big thing I understood is how important math ad backround/former understanding of the topic really is. If I didn't know anything about how neurons or LLMs work, I literally would have had no idea what to do at all. Understanding the role of bias and f( the neuron's weight)  vs. features(the patient's value) and how the training/learning part would actually work in a super broad sense was really important to having this work properly. When trying to fix all these gaps, there was a lot of back-and-forth work between Google, notes, "what does this mean" or "is this correct/on the right track" messages to Claude, etc. But overall I think I got a lot of input and exerience which I got from completing this project, which I wouldn't of have in a class.

> Finally, as a part of completing the portfolio project, to what extent has
> your perspective of software development changed, if at all? In other words,
> is software development something you still enjoy? If not, why not?

Answer:

If anything, I am more interested and excited to make more things now. The process itself was so annoying and frustrating at times, but overall, looking at what I built, it was fun to go through the stages and see the progress being made. From just making a proof of concept to actually having done it and trying to fix the mistakes and seeing it come to life more every time I completed a task, it was really cool and fun to do. Before this, I never actually finished a personal project of mine, so I'm glad that I finally finished one now. At the begenning /before this class/project, I really thought of software engineering as a surface-level thing, but now, after making a class and methods from scratch and seeing each part built off of another, it is something I enjoy learning about.

> One of the challenges of completing the portfolio project is picking up a lot
> of skills on your own. Some of these skills are, of course, software skills.
> However, there are plenty of other skills you may have picked up through
> this process. Therefore, the first question is what skills did you pick up
> through this process?

Answer:

Non-software skills - splitting a big project into multiple parts, managing a deadline (12/9) around other commitments, reading documentation and debugging methodically, explaining technical ideas to myself and others
- Java interfaces vs. abstract classes vs. classes, @Override, final, static, packages and package-info.java
- design by contract: requires, ensures, updates, #this, mathmodel, initially, convention and correspondence, and assert for preconditions
- JUnit testing covering every method
- Checkstyle and clean code-  named constants instead of magic numbers, Javadoc, line length
- git and GitHub Desktop
- ML basics- weights, bias, sigmoid, error, learning rate, training loops, interpretability

> The follow-up question is: could you rephrase these skills you picked up
> as bullet points that you could put on a resume? Try it below.

Answer:

- Built a Java component following the OSU discipline with 2 interfaces, an abstract class and a kernel implementation
- Created 5 kernel methods, 4 secondary methods, plus equals, hashCode and toString
- Created 44 JUnit tests covering a tolerance for comparing doubles, and tests that confirm a method leaves the object unchanged
- Built logistic-regression training- a sigmoid neuron with gradient-descent-style updates
- Practiced interpretability, reporting which feature drives the prediction
- Built 2 use cases- patient risk prediction, and a logic gate that learns AND, OR and NAND, plus a demonstration of the XOR limit of a single neuron

> Next, how has working on this project affected your career trajectory?
> In other words, do you now hate the topic you picked? Or, are you even more
> interested in it? Both outcomes are valuable to your personal development.

Answer:

I think that this project led me closer to what I have been wanting to do: Healthcare + AI. I did some research with STATE this past summer, and it was a nice opportunity to look into the model and analyze it a bit, but it was not really what I wanted to do. I am also a teacher for the AI sandbox in my scholars group here at OSU, but that is very surface-level work, and I don't really enjoy it at all.  In this project, my component predicts risk from health features, and I thought about ethics a bit (why I added the "not an actual medical tool" comment). Interpretability is also important; I focused on a little bit with the mostInfluencialFeature method- the method basically tells which input matters the most. I also taught myself how a neuron really works and the mathematics behind it, which I really enjoyed. I learned about them a bit this summer when researching, but it was fun to actually create one from scratch and see how that would work. I can also use this project to build off of for future projects if I wanted to, for example, by making the scale of this single neuron bigger, adding multiple neurons to this, etc.


> Finally, consider the skills you've picked up and your current career
> trajectory. What are some things you could do to continue on your
> career trajectory? Also, who are some mentors you could contact to help
> you stay on your path?

Answer:

I could try to expand on this project by stacking multiple neurons like this into layers and making it go through more logic gates, or make it learn XOR. I can also try doing this on a real public dataset; I want to publish this and set up GitHub Actions as well. I could probably use this in hackathons or continue research with this as well. Some mentors include my professors and TAs which I could go to and ask for help or any advice. I could also reach out to some upperclassmen or other classmates who have taken classes I plan to take or have done something I want to learn more about. I also recently met some people working on their own project at a cafe who also have jobs and a set career path (completely random), and I was talking to them, and they gave me some pretty good advice, so I would be able to reach out to them as well.

### Changelog



At the end of every assignment, you should update the
[CHANGELOG.md](../../CHANGELOG.md) file found in the root of the project folder.
Here's what I would expect to see at the minimum:

```markdown
# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Calendar Versioning](https://calver.org/) of
the following form: YYYY.0M.0D.

## YYYY.MM.DD

### Added

- Designed test suite for <!-- insert name of component here --> component
- Designed two different use cases for <!-- insert name of component here --> component

### Updated

- Changed design to include ...

```

Here `YYYY.MM.DD` would be the date of your submission, such as 2024.04.21.

You may notice that things are nicely linked in the root CHANGELOG. If you'd
like to accomplish that, you will need to make GitHub releases after each pull
request merge (or at least tag your commits). This is not required.

### Submission



Assuming that your project is in a GitHub repo somewhere and your changes are on
a proof-of-concept branch, then what we'll want you to do is create a pull
request of all your changes. Pull requests are pretty easy to make if you're
using GitHub Desktop. Just click the `Branch` tab and select
`Create pull request`. This should pull up your browser with the pull request
form ready to complete. Give your pull request a good title like "Completed Part
6 of the Portfolio Project" and briefly describe what you've done. Then, click
"Create pull request".

If all goes well, you should have a pull request that you can submit to Carmen
via its URL. The URL should be in the form:
`https://github.com/username/repo-name/pull/#`

**Note**: you are the owner of the repo, so you are not required to wait for
feedback before merging. After all, the main purpose of the pull request is to
put all your changes in once place for a code review. However, I highly
recommend keeping the pull request open until at least a peer has had a chance
to look over your changes. Otherwise, you defer needed changes to later pull
requests, which could sacrifice the overall quality of your work or result in
major rework.

### Peer Review

Following the completion of this assignment, you will be assigned three
students' component abstract classes for review. Please do not spend a ton of
time on your reviews, **perhaps 10-15 minutes each**. Your job during the peer
review process is to help your peers work through the logic of their implementations
and identify gaps in their use of design-by-contract (i.e., forgetting checks
for preconditions). If something seems wrong to you, it's probably a good hunch,
so make sure to point it out.

When reviewing your peers' assignments, please treat them with respect. We
recommend using the following feedback rubric to ensure that your feedback is
both helpful and respectful (you may want to render the markdown as HTML or a
PDF to read this rubric as a table).

| Criteria of Constructive Feedback | Missing                                                                                                                           | Developing                                                                                                                                                                                                                                | Meeting                                                                                                                                                               |
| --------------------------------- | --------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Specific                          | All feedback is general (not specific)                                                                                            | Some (but not all) feedback is specific and some examples may be provided.                                                                                                                                                                | All feedback is specific, with examples provided where possible                                                                                                       |
| Actionable                        | None of the feedback provides actionable items or suggestions for improvement                                                     | Some feedback provides suggestions for improvement, while some do not                                                                                                                                                                     | All (or nearly all) feedback is actionable; most criticisms are followed by suggestions for improvement                                                               |
| Prioritized                       | Feedback provides only major or minor concerns, but not both. Major and minar concerns are not labeled or feedback is unorganized | Feedback provides both major and minor concerns, but it is not clear which is which and/or the feedback is not as well organized as it could be                                                                                           | Feedback clearly labels major and minor concerns. Feedback is organized in a way that allows the reader to easily understand which points to prioritize in a revision |
| Balanced                          | Feedback describes either strengths or areas of improvement, but not both                                                         | Feedback describes both strengths and areas for improvement, but it is more heavily weighted towards one or the other, and/or descusses both but does not clearly identify which part of the feedback is a strength/area for improvement  | Feedback provides balanced discussion of the document's strengths and areas for improvement. It is clear which piece of feedback is which                             |
| Tactful                           | Overall tone and language are not appropriate (e.g., not considerate, could be interpreted as personal criticism or attack)       | Overall feedback tone and language are general positive, tactul, and non-threatening, but one or more feedback comments could be interpretted as not tactful and/or feedback leans toward personal criticism, not focused on the document | Feedback tone and language are positive, tactful, and non-threatening. Feedback addesses the document, not the writer                                                 |

### Assignment Feedback

If you'd like to give feedback for this assignment (or any assignment, really),
make use of [this survey][survey]. Your feedback helps make assignments
better for future students.



[survey]: https://forms.gle/dumXHo6A4Enucdkq9
