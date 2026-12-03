Soccer Simulator — Current Issues and Ideas
Current focus
Phase 1: Match initialization

Goal: Run Game.java and initialize a valid kickoff state from the four input files before implementing advanced player behavior.
Current issues
These issues were identified through source-code review and have not yet been verified by running tests.
- [ ] Game.java: Initialize both teams before accessing their possession state.
- [ ] Game.java: Fix the coin-flip expression, which currently always returns 1.
- [ ] Game.java: Complete roster and tactic input parsing. The current Scanner reads a string rather than opening the roster file.
- [ ] Game.java: Remove redundant player placement calls; the SoccerField constructor already places both teams.
- [ ] Player.java: Assign the player's name in the constructor.
- [ ] Roster files: Update both files to include nine ratings instead of seven, adding vision and intelligence.
- [ ] SoccerField.java: Review spaceIsFilled() so kickoff placement checks already positioned players rather than unplaced players at default coordinates.
- [ ] Tactic.java: Prevent midfielder counts from accumulating when formations are parsed repeatedly.
Development roadmap
Phase 1: Match initialization
Successfully initialize a complete match.
- [ ] Finish reading roster input files
- [ ] Finish reading tactical input files
- [ ] Initialize both teams
- [ ] Determine kickoff possession
- [ ] Validate initial player positioning
- [ ] Assign initial ball possession
Phase 2: Core simulation loop
Make simulated time advance correctly.
- [ ] Implement the 0.25-second slice loop
- [ ] Track elapsed match time
- [ ] Track each player's current action
- [ ] Track remaining action duration
- [ ] Separate decision and state-update stages
- [ ] Establish a single source of truth for possession
Phase 3: Movement and ball mechanics
Make players and the ball physically interact.
- [ ] Player movement and speed
- [ ] Movement direction
- [ ] Ball movement and velocity
- [ ] Passing to a stationary teammate
- [ ] Receiving and controlling the ball
- [ ] Basic interception detection
Phase 4: Player perception
Determine what information a player has access to.
- [ ] Player facing direction
- [ ] Angular field of vision
- [ ] Distance-based awareness
- [ ] Detect visible teammates and opponents
- [ ] Basic scanning behavior
- [ ] Last-known-position memory
Phase 5: Decision-making
Allow players to independently select actions.
- [ ] Generate possible actions
- [ ] Filter out unsuitable actions
- [ ] Calculate probability of success
- [ ] Calculate risk and reward
- [ ] Evaluate match context and tactics
- [ ] Select an action
Phase 6: Football behavior
Allow continuous football to emerge.
- [ ] Passing and receiving
- [ ] Off-ball attacking movement
- [ ] Defensive positioning
- [ ] Tracking runs and pressing
- [ ] Dribbling and tackling
- [ ] Shooting and goalkeeping
- [ ] Transitions between attack and defense
Phase 7: Complete match
Simulate a full 90-minute match.
- [ ] Goals and score tracking
- [ ] Out-of-bounds detection
- [ ] Restarts and set pieces
- [ ] Halftime and switching sides
- [ ] Offside and basic fouls
- [ ] Match statistics and event logging
Phase 8: Realism and validation
Make results statistically and tactically believable.
- [ ] Repeatable random seeds
- [ ] Run simulations in batches
- [ ] Compare outcomes with real matches
- [ ] Test attribute sensitivity
- [ ] Test tactical sensitivity
- [ ] Calibrate probabilities and behavior
Ideas backlog
Preserve these ideas for their relevant development phases. They are not current implementation tasks.
Category	Ideas to preserve
Perception	Body vs. head orientation, peripheral vision, scanning, spatial memory, blind spots
Intelligence	Anticipation, opportunity recognition, predicting player movement
Decision-making	Risk versus reward, filtering nonsensical actions, comparing possible outcomes
Psychology	Match stakes, pressure, morale, mental strength, instinctive decisions
Tactical behavior	Pressing intensity, formation changes, player instructions, team coordination
Action execution	Cancelable actions, multi-slice actions, simultaneous reactions
Advanced mechanics	Through balls, aerial duels, acceleration, turning speed
Realism	Emergent behavior, statistical validation, different player personalities


First milestone
Simulate the first five seconds of a match. Begin with a valid kickoff state, then incrementally introduce time slices, scripted movement, passing, receiving and basic reactions.
Development workflow
- Keep only one active implementation task at a time.
- Record new ideas in the backlog instead of interrupting the current task.
- Test each task before marking it complete.
- Revisit the roadmap as dependencies become clearer.
