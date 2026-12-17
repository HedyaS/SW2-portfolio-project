
# FeatureNeuron

An artificial neuron, built from scratch, that learns from labeled data and explains its own predictions.  The weights are labeled by feature names (e.g. "bloodPressure", "cholesterol"). After training, it can report which feature had the biggest impact on its prediction.
This is a portfolio project for Software 2 at OSU.

## Why I Built This

This idea stemmed from my interest in healthcare and AI. I have some previous experience from the summer of 2026; I was part of an Algoverse group researching Arc Institute's STATE virtual cell model, and the big question for each of these projects is along the lines of "which inputs matter". From my previous experience, I have a strong interest in which features of a larger component play deciding roles and how much, whether that be in a singular artificial neuron or a larger biological model. Building and seeing the inner workings of a single artificial neuron helped me see those connections at a deeper level, and I think it was an interesting starting point to explore those bigger connections.

## What It Can Do

There are several methods (kernel and secondary) within this component that are able to do the following:
- `addFeature`: adds a feature with a starting weight
- `predict`: gives a value between 0 and 1
- `train`: learns from labeled examples
- `mostInfluentialFeature`: reports which input drives the prediction


## Quick Example

```java
FeatureNeuron neuron = new FeatureNeuron1L();
neuron.addFeature("bloodPressure", 0.0);
neuron.addFeature("BMI", 0.0);
neuron.addFeature("cholesterol", 0.0);

Map<String, Double> patient = new Map1L<>();
patient.add("bloodPressure", 0.3);
patient.add("BMI", 0.4);
patient.add("cholesterol", 0.9);

neuron.train(patient, 1.0, 0.5);    // label 1 = high risk, learning rate 0.5
System.out.println(neuron.predict(patient));          // about 0.626 (was 0.5)
System.out.println(neuron.mostInfluentialFeature());  // cholesterol
```

After a single training step, the prediction for this patient moves from
0.5 toward 1, and the neuron already reports cholesterol as the feature
with the most influence.



## Use Cases

- **`PatientRiskDemo`** trains a neuron on six made-up patients' data: blood pressure, BMI, cholesterol. Before training, every prediction is 0.5., and after 1000 rounds, high-risk patients are predicted near 1 and low-risk patients near 0, and `mostInfluentialFeature` reports [result], in this case cholesterol.
- **`LogicGate`** uses a `FeatureNeuron` *inside* another class as its representation. Each gate learns its behavior from a truth table: it learns AND, OR, and NAND correctly, but not XOR. A single neuron can only separate true from false with one straight line, and XOR needs two,  and that is why real neural networks stack neurons into layers.


## How It's Built

This project follows the OSU component discipline and is built following the portfolio project template (below: 'Portfolio Project Set Up Instructions (Original README)')

- `FeatureNeuronKernel`: the minimal methods
- `FeatureNeuron`: prediction, training, and interpretability
- `FeatureNeuronSecondary`: built only from kernel methods
- `FeatureNeuron1L`: stores the data as a Map plus a bias

## Design Decisions

- **Why a `Map` for the weights:** every feature has a unique name, which is exactly how `Map` keys work, so duplicate names are impossible by design. It also made each kernel method simple (`addFeature` is `Map.add`, `hasFeature` is `Map.hasKey`, `numFeatures` is `Map.size`) and lets the neuron look up a feature's value by name quickly during training.
- **Why `hasFeature` is in the kernel:** `addFeature` requires that the name isn't already a feature, but my original kernel gave callers no way to check that, so when I noticed, I added `hasFeature` in part 4 so every caller, including my own secondary methods, can check the precondition before calling `addFeature`.
- **Why feature names are just `String`s:** the component doesn't know or care what the features mean. Whoever uses it picks the names, so the same neuron works for patient data (`"bloodPressure"`, `"cholesterol"`) and for logic gates (`"a"`, `"b"`). I change my demo's features without touching a single line of the component.

## Project Structure


```text
src/
    PatientRiskDemo.java          use case 1: patient risk prediction
    LogicGate.java                use case 2: logic gates that learn
    components/featureneuron/
        FeatureNeuronKernel.java      kernel interface
        FeatureNeuron.java            enhanced interface
        FeatureNeuronSecondary.java   secondary + common methods
        FeatureNeuron1L.java          kernel implementation

test/components/featureneuron/
    FeatureNeuron1LTest.java      kernel + Standard method tests
    FeatureNeuronTest.java        secondary + common method tests
doc/                              assignment write-ups (parts 1-6)
lib/                              OSU components.jar and JUnit
```


## Running It

1. Open the project folder in VS Code (with the Java extensions installed). The OSU `components.jar` and JUnit are already in `lib/`.
2. **Run a demo:** open `PatientRiskDemo.java` or `LogicGate.java` and clic **Run** above `main`.
3. **Run the tests:** open the **Testing** tab (beaker icon) and run all tests. All 44 should pass.

## What I Learned

- Layering only really clicked once I had to use it- in my proof of concept, I could read the fields directly, but when I rewrote the same logic in the abstract class using only kernel methods, that is when I really understood why the kernel/secondary split exists: the secondary code works no matter how the data is stored.
- Contracts and asserts catch real bugs- when I changed my demo's features, a name mismatch ("cholesterol" vs. "scholestoral") crashed right away with a clear precondition message instead of quietly giving wrong answers so I had to go back and fix that.
- Code that compiles can still be wrong. Typing `label = this.predict(...)` instead of `label - this.predict(...)` compiled fine but meant the neuron never actually learned, and so I noticed that testing against hand-calculated values is what catches mistakes like that.
- "Learning" is just small corrections, repeated- watching my neuron go from guessing 0.5 for everything to 0.99 and 0.00, one nudge at a time, made the idea behind much larger AI models (including LLMs) feel a lot less mysterious. I knew that those small nudges was what was happening, but building it and seeing it happen at this scale made me understand more clearly how it works.
- My logic gate learned AND, OR, and NAND but could never learn XOR, which showed me firsthand why real neural networks use layers and what type of limits one neuron has.


## What's Next

Right now the demos use hard-coded example data, so a next step would be to create a program that reads any CSV file, uses its header row as the feature names, and trains a FeatureNeuron on that real data. I could also take this a bit further by connecting multiple artificial neurons into layers to build a small nearual network. This would be able to learn things that a single neuron cannot: for example, XOR. This would also be one of the smaller basic building blocks which play into much larger models such as LLMs.

## Disclaimer

The patient data is made up for demonstration, and this is not a medical tool.

## Acknowledgments

Built from the OSU Software 2 portfolio project template by jrg94









# Portfolio Project Set Up Instructions (Original README by jrg94)

The purpose of this repo is to provide a framework for creating your own
component in the software sequence discipline. If you were unsure whether
or not to make your own, consider the following testimonial:

> I really enjoyed the portfolio project! It gave me a stronger understanding
> of the OSU software discipline while also giving me the flexibility to
> design something that reflected my interests. This made the experience
> rewarding and enjoyable as I created a product I was proud of!

Given the proliferation of LLMs and their ability to one-shot something
like this, I once considered getting rid of this project. If you're reading
this, you have the following student's mildly edited testimonial to thank:

> I recently heard that you were considering removing the portfolio project
> from future semesters, and I wanted to share my experience because that
> **assignment genuinely helped me discover my interest in control systems.**
>
> After taking your class, I joined \[a control systems lab\] over the summer.
> There, I worked on autonomous vehicle systems, including PID controller tuning
> and real-vehicle testing.
>
> It was exciting to go from writing a PID controller for a class project to
> seeing how PID tuning affects the behavior of a real vehicle just a few months
> later. I've attached a photo of our research vehicle at the testing site; in
> case you'd be interested in seeing where that project eventually led me.
>
> Looking back, I feel that your portfolio project accomplished exactly what it
> was intended to do for me: it encouraged me to explore something I was genuinely
> interested in and helped shape the direction I now hope to pursue in graduate
> school and my career.
>
> Thank you again for your time and for making that project part of the course.
> It really made a difference for me.

Hopefully, this also encourages you to complete the project honestly. I would
rather not grade something that you have not written. It's genuinely
soul-crushing.

## Recommended Steps to Get Started

When starting your portfolio project, the following steps should make your life
a bit easier.

### Step 1: Create a Repo From This Template



Assuming you're reading this README from GitHub, you can make use of this
repo by clicking the `Use this template` button in the top-right corner of
this page. If you can't find the button, [this link][use-this-template]
should work as well. Personally, I would recommend using the
`Create a new repository` option, which will allow you to name the
repository after your component. Given that you will be submitting pull
requests to me through Carmen, you'll want to make sure your repository
is public. Then, you can click `Create repository`. After that, you can
go through all the usual steps of cloning a repository on your system to
get to work. I use GitHub Desktop to clone projects, and it has a nice
feature of letting you open a repo directly in VSCode from the
`Repository` menu.

### Step 2: Install Recommended Plugins



When you open VSCode with this project, you should get a notification in the
bottom right corner that there are some recommended extensions to install.
Click Install all. If you ignored this message or it never came up, feel free
to press CTRL+SHIFT+P and type "Show Recommended Extensions". Install all of the
extensions listed.

### Step 3: Install the Latest JDK



If you do not have an available JDK on your system, you may be prompted to
install one by VSCode. The default seems to be Red Hat's OpenJDK, which seems to
require you to register for an account or to install on the command line.
Regardless, there is no mac support. As a result, I would just recommend
installing the latest JDK [directly from Oracle's site][jdk-downloads].

### Step 4: Add Key Libraries to Project



As you are probably all aware at this point, you need the components jar to get
anything running. My advice is to [download it from here][components-jar]. Then,
drop it into the `lib` folder in the project. Git automatically ignores anything
you put here by default, so don't worry about committing it to version control.

Similarly, you will need the testing APIs (e.g., JUnit). Perhaps the easiest way
to include them in your project is to click the beaker symbol in the left
sidebar; it's right below the extensions button which looks like four squares.
If you do not see this button, try creating a Java file in `src`. From there,
you can click "Enable Java Tests" and then click "JUnit" from the
dropdown. That's it! You should now see the two JUnit libraries in the lib
folder.

**Note**: if you're using VSCode for class projects, you might be wondering
why you never had to do this. In general, it's bad practice to commit binaries
to version control. However, we have no way of managing dependencies with the
custom `components.jar`, so I included them directly in the template. I did not
include them here, so you could see how it might be done from scratch. If at any
point you're struggling with Step 3, just copy the lib folder from the monorepo
template.

## Next Steps



Now that you have everything setup, you can begin crafting your component. All
of the directions you need to get started are in the
[DIRECTIONS.md](doc/DIRECTIONS.md) file under the docs folder.

[components-jar]: https://cse22x1.engineering.osu.edu/common/components.jar
[jdk-downloads]: https://www.oracle.com/java/technologies/downloads/
[use-this-template]: https://github.com/new?template_name=portfolio-project&template_owner=jrg94
